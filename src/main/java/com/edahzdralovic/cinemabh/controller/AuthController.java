package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.*;
import com.edahzdralovic.cinemabh.exception.AuthException;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.edahzdralovic.cinemabh.service.AuthService;
import com.edahzdralovic.cinemabh.service.VerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ( "/api/auth" )
@RequiredArgsConstructor
public class AuthController {
  private final AuthService authService;
  private final UserRepository userRepository;
  private final VerificationService verificationService;


  @PostMapping ( "/register" )
  public ResponseEntity < UserResponseDto > register(@RequestBody AuthRequestDto request) {
    return ResponseEntity.ok( authService.register( request ) );
  }

  @PostMapping ( "/login" )
  public ResponseEntity < AuthResponse > login(@RequestBody AuthRequestDto request) {
    return ResponseEntity.ok( authService.login( request ) );
  }

  @PostMapping ( "/refresh" )
  public ResponseEntity < AuthResponse > refresh(@RequestBody RefreshTokenRequest request) {
    return ResponseEntity.ok( authService.refreshToken( request.refreshToken() ) );
  }

  @PostMapping ( "/logout" )
  public ResponseEntity < String > logout(Authentication authentication) {
    if ( authentication != null ) {
      authService.logout( authentication.getName() );
    }
    return ResponseEntity.ok( "Logged out successfully" );
  }

  @PostMapping ( "/verify" )
  public ResponseEntity < ? > verify(@RequestBody VerifyDto dto) {
    User user = userRepository.findByEmail( dto.email() );

    AuthResponse auth =
        verificationService.verify( user, dto.code(), dto.type() );
    userRepository.save( user );
    if ( auth != null ) {
      return ResponseEntity.ok( auth );
    }

    return ResponseEntity.ok().build();
  }

  @PostMapping ( "/forgot-password" )
  public ResponseEntity < Void > forgot(@RequestBody UserResponseDto dto) {
    authService.forgotPassword( dto.email() );

    return ResponseEntity.ok().build();
  }

  @PostMapping ( "/reset-password" )
  public ResponseEntity < Void > reset(@RequestBody ResetPasswordDto dto) {
    authService.resetPassword( dto );

    return ResponseEntity.ok().build();
  }

  @PostMapping ( "/resend-verification" )
  public ResponseEntity < Void > resend(@RequestBody VerifyDto dto) {

    User user = userRepository.findByEmail( dto.email() );

    if ( user == null )
      throw new AuthException( "USER_NOT_FOUND" );

    verificationService.generate( user, dto.type() );

    return ResponseEntity.ok().build();
  }
}
