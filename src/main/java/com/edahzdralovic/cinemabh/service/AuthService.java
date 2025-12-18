package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.AuthRequestDto;
import com.edahzdralovic.cinemabh.dto.AuthResponse;
import com.edahzdralovic.cinemabh.dto.ResetPasswordDto;
import com.edahzdralovic.cinemabh.dto.UserResponseDto;
import com.edahzdralovic.cinemabh.exception.badrequest.InvalidCredentialsException;
import com.edahzdralovic.cinemabh.exception.badrequest.InvalidEmailException;
import com.edahzdralovic.cinemabh.exception.badrequest.InvalidPasswordException;
import com.edahzdralovic.cinemabh.exception.conflict.UserAlreadyExistsException;
import com.edahzdralovic.cinemabh.exception.forbidden.EmailNotVerifiedException;
import com.edahzdralovic.cinemabh.exception.notfound.UserNotFoundException;
import com.edahzdralovic.cinemabh.exception.unauthorized.SessionExpiredException;
import com.edahzdralovic.cinemabh.model.RefreshToken;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.model.enums.UserRoleEnum;
import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.edahzdralovic.cinemabh.security.JWTService;
import com.edahzdralovic.cinemabh.util.EmailValidator;
import com.edahzdralovic.cinemabh.util.PasswordValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

import static com.edahzdralovic.cinemabh.util.StringConstants.ACCESS_TOKEN_KEY_WORD;
import static com.edahzdralovic.cinemabh.util.StringConstants.REFRESH_TOKEN_KEY_WORD;

@Service
@RequiredArgsConstructor
public class AuthService{
   private final UserRepository userRepository;
   private final JWTService jwtService;
   private final RefreshTokenService refreshTokenService;
   private final BCryptPasswordEncoder passwordEncoder;
   private final VerificationService verificationService;

   @Value("${COOKIE_SECURE}")
   private boolean cookieSecure;

   public UserResponseDto register(AuthRequestDto request){
      if(!EmailValidator.isValid(request.email())){
         throw new InvalidEmailException();
      }

      if(!PasswordValidator.isValid(request.password())){
         throw new InvalidPasswordException();
      }

      if(userRepository.findByEmail(request.email()) != null){
         throw new UserAlreadyExistsException();
      }
      User user = new User();
      String fullName = request.email().substring(0, request.email().indexOf("@"));
      user.setEmail(request.email());
      user.setFullName(fullName);
      user.setPasswordHash(passwordEncoder.encode(request.password()));
      user.setRole(UserRoleEnum.CUSTOMER);
      user.setCreatedAt(new Timestamp(System.currentTimeMillis()));
      user.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
      User saved = userRepository.save(user);
      verificationService.generate(saved, VerificationType.EMAIL_VERIFY);

      return new UserResponseDto(saved.getEmail());
   }

   public ResponseEntity <?> login(AuthRequestDto request){
      User user = userRepository.findByEmail(request.email());

      if(user == null || !passwordEncoder.matches(request.password(), user.getPasswordHash())){
         throw new InvalidCredentialsException();
      }

      if(!user.isEmailVerified()){
         throw new EmailNotVerifiedException();
      }

      String access = jwtService.generateAccessToken(user.getEmail());
      RefreshToken rt = refreshTokenService.createRefreshToken(user);

      long accessMaxAge = 10 * 60;
      long refreshMaxAge = request.rememberMe() ? 30 * 24 * 60 * 60 : -1;

      ResponseCookie accessCookie = ResponseCookie.from(ACCESS_TOKEN_KEY_WORD, access)
         .httpOnly(true)
         .secure(cookieSecure)
         .path("/")
         .sameSite(cookieSecure ? "None" : "Lax")
         .maxAge(accessMaxAge)
         .build();

      ResponseCookie refreshCookie = ResponseCookie.from(REFRESH_TOKEN_KEY_WORD, rt.getTokenHash())
         .httpOnly(true)
         .secure(cookieSecure)
         .path("/")
         .sameSite(cookieSecure ? "None" : "Lax")
         .maxAge(refreshMaxAge)
         .build();

      return ResponseEntity.ok()
         .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
         .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
         .build();
   }


   public AuthResponse refreshToken(String refreshTokenString){
      return refreshTokenService.findByToken(refreshTokenString)
         .map(refreshTokenService::verifyExpiration)
         .map(RefreshToken::getUser)
         .map(user -> {
            String accessToken = jwtService.generateAccessToken(user.getEmail());

            return new AuthResponse(
               accessToken,
               refreshTokenString
            );
         })
         .orElseThrow(SessionExpiredException::new);
   }

   public ResponseEntity <?> refresh(String refreshTokenString){
      AuthResponse response = refreshToken(refreshTokenString);

      String newAccess = response.accessToken();

      ResponseCookie accessCookie = ResponseCookie.from(ACCESS_TOKEN_KEY_WORD, newAccess)
         .httpOnly(true)
         .secure(cookieSecure)
         .path("/")
         .sameSite(cookieSecure ? "None" : "Lax")
         .maxAge(10 * 60)
         .build();

      return ResponseEntity.ok()
         .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
         .build();
   }

   public void logout(String email){
      User user = userRepository.findByEmail(email);

      if(user != null){
         refreshTokenService.deleteByUser(user);
      }
   }

   public void forgotPassword(String email){
      User user = userRepository.findByEmail(email);
      if(user == null){
         throw new UserNotFoundException();
      }
      verificationService.generate(
         user,
         VerificationType.PASSWORD_RESET
      );
   }

   public void resetPassword(ResetPasswordDto dto){
      User user = userRepository.findByEmail(dto.email());
      if(user == null)
         throw new UserNotFoundException();
      user.setPasswordHash(
         passwordEncoder.encode(dto.newPassword())
      );
      userRepository.save(user);
   }

   public void logoutByRefreshToken(String refreshToken) {
      refreshTokenService.findByToken(refreshToken)
         .ifPresent(refreshTokenService::delete);
   }

}
