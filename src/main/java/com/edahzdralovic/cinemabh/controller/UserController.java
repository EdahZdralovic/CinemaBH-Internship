package com.edahzdralovic.cinemabh.controller;


import com.edahzdralovic.cinemabh.dto.AuthResponse;
import com.edahzdralovic.cinemabh.dto.RefreshTokenRequest;
import com.edahzdralovic.cinemabh.dto.UsersDto;
import com.edahzdralovic.cinemabh.model.Users;
import com.edahzdralovic.cinemabh.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping ("/api/auth")
@RequiredArgsConstructor
public class UserController {
     private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UsersDto> register(@RequestBody UsersDto userDto) {
        return ResponseEntity.ok(userService.register(userDto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody UsersDto userDto) {
        return ResponseEntity.ok(userService.login(userDto));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(userService.refreshToken(request.refreshToken()));
    }

    @PostMapping("/logout")
    public ResponseEntity <String> logout(Authentication authentication) {
        if (authentication != null) {
            userService.logout(authentication.getName());
        }
        return ResponseEntity.ok("Logged out successfully");
    }
}
