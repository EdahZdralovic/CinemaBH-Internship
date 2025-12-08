package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.AuthRequestDto;
import com.edahzdralovic.cinemabh.dto.AuthResponse;
import com.edahzdralovic.cinemabh.dto.ResetPasswordDto;
import com.edahzdralovic.cinemabh.dto.UserResponseDto;
import com.edahzdralovic.cinemabh.exception.AuthException;
import com.edahzdralovic.cinemabh.exception.InvalidCredentialsException;
import com.edahzdralovic.cinemabh.exception.UserAlreadyExistsException;
import com.edahzdralovic.cinemabh.model.RefreshToken;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.model.enums.UserRoleEnum;
import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.edahzdralovic.cinemabh.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
@RequiredArgsConstructor
public class AuthService {
  private final UserRepository userRepository;
  private final JWTService jwtService;
  private final AuthenticationManager authenticationManager;
  private final RefreshTokenService refreshTokenService;
  private final BCryptPasswordEncoder passwordEncoder;
  private final VerificationService verificationService;

  public UserResponseDto register(AuthRequestDto request) {

    if ( userRepository.findByEmail( request.email() ) != null )
      throw new UserAlreadyExistsException( request.email() );

    User user = new User();
    String fullName = request.email().substring( 0, request.email().indexOf( "@" ) );
    user.setEmail( request.email() );
    user.setFullName( fullName );
    user.setPasswordHash( passwordEncoder.encode( request.password() ) );
    user.setRole( UserRoleEnum.CUSTOMER );
    user.setEmailVerified( false );
    user.setCreatedAt( new Timestamp( System.currentTimeMillis() ) );
    user.setUpdatedAt( new Timestamp( System.currentTimeMillis() ) );
    User saved = userRepository.save( user );
    verificationService.generate( user, VerificationType.EMAIL_VERIFY );

    return new UserResponseDto( saved.getEmail() );
  }

  public AuthResponse login(AuthRequestDto request) {
    User user = userRepository.findByEmail( request.email() );

    if(user == null)
      throw new InvalidCredentialsException();

    if(!passwordEncoder.matches(request.password(), user.getPasswordHash()))
      throw new InvalidCredentialsException();

    if(!user.isEmailVerified())
      throw new AuthException("EMAIL_NOT_VERIFIED");

    String accessToken = jwtService.generateAccessToken( user.getEmail() );
    RefreshToken refreshToken = refreshTokenService.createRefreshToken( user );
    long expiresAt = jwtService.extractExpirationUnix( accessToken );
    return new AuthResponse(
        accessToken,
        refreshToken.getTokenHash(),
        expiresAt
    );
  }

  public AuthResponse refreshToken(String refreshTokenString) {
    return refreshTokenService.findByToken( refreshTokenString )
        .map( refreshTokenService::verifyExpiration )
        .map( RefreshToken::getUser )
        .map( user -> {
          String accessToken = jwtService.generateAccessToken( user.getEmail() );
          long expiresAt = jwtService.extractExpirationUnix( accessToken );
          return new AuthResponse(
              accessToken,
              refreshTokenString,
              expiresAt
          );
        } )
        .orElseThrow( () -> new RuntimeException( "Invalid refresh token" ) );
  }

  public void logout(String email) {
    User user = userRepository.findByEmail( email );
    if ( user != null ) {
      refreshTokenService.deleteByUser( user );
    }
  }

  public void forgotPassword(String email) {
    User user = userRepository.findByEmail(email);
    if (user == null) {
      System.out.println("Email is not registered.");
      throw new AuthException("Email is not registered.");
    }
    verificationService.generate(
        user,
        VerificationType.PASSWORD_RESET
    );
  }

  public void resetPassword(ResetPasswordDto dto) {
    User user = userRepository.findByEmail( dto.email() );
    if ( user == null )
      throw new RuntimeException( "USER NOT FOUND" );
    user.setPasswordHash(
        passwordEncoder.encode( dto.newPassword() )
    );
    userRepository.save( user );
  }

}
