package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.AuthRequestDto;
import com.edahzdralovic.cinemabh.dto.ResetPasswordDto;
import com.edahzdralovic.cinemabh.dto.UserResponseDto;
import com.edahzdralovic.cinemabh.dto.VerifyDto;
import com.edahzdralovic.cinemabh.exception.notfound.UserNotFoundException;
import com.edahzdralovic.cinemabh.exception.unauthorized.SessionExpiredException;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.edahzdralovic.cinemabh.service.AuthService;
import com.edahzdralovic.cinemabh.service.VerificationService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static com.edahzdralovic.cinemabh.util.CookieUtils.extractCookie;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController{
   private final AuthService authService;
   private final UserRepository userRepository;
   private final VerificationService verificationService;
   @Value("${COOKIE_SECURE}")
   private boolean cookieSecure;


   @PostMapping("/register")
   public ResponseEntity <UserResponseDto> register(@RequestBody AuthRequestDto request){
      return ResponseEntity.ok(authService.register(request));
   }

   @PostMapping("/login")
   public ResponseEntity <?> login(@RequestBody AuthRequestDto request){
      return authService.login(request);
   }

   @PostMapping("/refresh")
   public ResponseEntity <?> refresh(HttpServletRequest request){

      String refreshToken = extractCookie(request, "refresh_token");

      if(refreshToken == null)
         throw new SessionExpiredException();

      return authService.refresh(refreshToken);
   }

   @PostMapping("/logout")
   public ResponseEntity <?> logout(HttpServletRequest request){
      String refreshToken = extractCookie(request, "refresh_token");

      if(refreshToken != null){
         authService.logoutByRefreshToken(refreshToken);
      }

      ResponseCookie clearAccess = ResponseCookie.from("access_token", "")
         .httpOnly(true)
         .secure(cookieSecure)
         .path("/")
         .sameSite("Lax")
         .maxAge(0)
         .build();

      ResponseCookie clearRefresh = ResponseCookie.from("refresh_token", "")
         .httpOnly(true)
         .secure(cookieSecure)
         .path("/")
         .sameSite("Lax")
         .maxAge(0)
         .build();

      return ResponseEntity.ok()
         .header(HttpHeaders.SET_COOKIE, clearAccess.toString())
         .header(HttpHeaders.SET_COOKIE, clearRefresh.toString())
         .build();
   }

   @PostMapping("/verify")
   public ResponseEntity <?> verify(@RequestBody VerifyDto dto){
      verificationService.verify(dto);
      return ResponseEntity.ok().build();
   }

   @PostMapping("/forgot-password")
   public ResponseEntity <Void> forgot(@RequestBody UserResponseDto dto){
      authService.forgotPassword(dto.email());

      return ResponseEntity.ok().build();
   }

   @PostMapping("/reset-password")
   public ResponseEntity <Void> reset(@RequestBody ResetPasswordDto dto){
      authService.resetPassword(dto);

      return ResponseEntity.ok().build();
   }

   @PostMapping("/resend-verification")
   public ResponseEntity <Void> resend(@RequestBody VerifyDto dto){
      User user = userRepository.findByEmail(dto.email());
      if(user == null)
         throw new UserNotFoundException();
      verificationService.generate(user, dto.type());
      return ResponseEntity.ok().build();
   }

   @GetMapping("/username")
   public ResponseEntity <?> username(Authentication auth){
      System.out.println("AUTH = " + auth);
      Authentication ctxAuth =
         SecurityContextHolder.getContext().getAuthentication();
      System.out.println("CTX AUTH = " + ctxAuth);

      if(auth == null){
         return ResponseEntity.ok(Map.of("auth", "null"));
      }
      return ResponseEntity.ok(Map.of(
         "email", auth.getName()
      ));
   }
}
