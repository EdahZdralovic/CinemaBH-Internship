package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.AuthRequestDto;
import com.edahzdralovic.cinemabh.dto.AuthResponse;
import com.edahzdralovic.cinemabh.dto.RefreshTokenRequest;
import com.edahzdralovic.cinemabh.dto.UserResponseDto;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.edahzdralovic.cinemabh.service.AuthService;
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
}
