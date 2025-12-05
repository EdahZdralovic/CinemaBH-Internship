package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.AuthRequestDto;
import com.edahzdralovic.cinemabh.dto.AuthResponse;
import com.edahzdralovic.cinemabh.dto.UserResponseDto;
import com.edahzdralovic.cinemabh.exception.InvalidCredentialsException;
import com.edahzdralovic.cinemabh.exception.UserAlreadyExistsException;
import com.edahzdralovic.cinemabh.model.RefreshToken;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.model.enums.UserRoleEnum;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.edahzdralovic.cinemabh.security.JWTService;
import lombok.AllArgsConstructor;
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

  public UserResponseDto register(AuthRequestDto request) {
    if ( userRepository.findByEmail( request.email() ) != null ) {
      throw new UserAlreadyExistsException( request.email() );
    }
    User user = new User();
    String fullName = request.email().substring( 0, request.email().indexOf( "@" ) );

    user.setEmail( request.email() );
    user.setFullName( fullName );
    user.setPasswordHash( passwordEncoder.encode( request.password() ) );
    user.setRole( UserRoleEnum.CUSTOMER );
    user.setCreatedAt( new Timestamp( System.currentTimeMillis() ) );
    user.setUpdatedAt( new Timestamp( System.currentTimeMillis() ) );
    User saved = userRepository.save( user );
    return new UserResponseDto( saved.getEmail() );
  }

  public AuthResponse login(AuthRequestDto request) {
    try {
      authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken( request.email(), request.password() )
      );
    } catch ( Exception e ) {
      throw new InvalidCredentialsException();
    }

    User user = userRepository.findByEmail( request.email() );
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
}
