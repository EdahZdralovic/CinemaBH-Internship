package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.AuthResponse;
import com.edahzdralovic.cinemabh.dto.UsersDto;
import com.edahzdralovic.cinemabh.model.RefreshToken;
import com.edahzdralovic.cinemabh.model.Users;
import com.edahzdralovic.cinemabh.model.enums.UserRoleEnum;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.edahzdralovic.cinemabh.security.JWTService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final JWTService jwtService;
    private final AuthenticationManager authenticationManager;
    private final RefreshTokenService refreshTokenService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    public UserService(
            UserRepository userRepository,
            JWTService jwtService,
            AuthenticationManager authenticationManager,
            RefreshTokenService refreshTokenService
    ) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.refreshTokenService = refreshTokenService;
    }
    public UsersDto register(UsersDto userDto) {
        Users user = new Users();
        String fullName = userDto.email().substring(0, userDto.email().indexOf("@"));

        user.setEmail(userDto.email());
        user.setFullName(fullName);
        user.setPasswordHash(encoder.encode(userDto.password()));
        user.setRole(UserRoleEnum.CUSTOMER);
        user.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        user.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
        Users saved = userRepository.save(user);

        return new UsersDto(saved.getEmail(), null); // Don't return password
    }
    public AuthResponse login(UsersDto userDto) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        userDto.email(),
                        userDto.password()
                ));
        if (authentication.isAuthenticated()) {
            Users user = userRepository.findByEmail(userDto.email());


            String accessToken = jwtService.generateAccessToken(userDto.email());
            RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

            return new AuthResponse(
                    accessToken,
                    refreshToken.getTokenHash(),
                    "Bearer",
                    jwtService.getAccessTokenValidity()
            );
        } else {
            throw new RuntimeException("Authentication failed");
        }
    }
    public AuthResponse refreshToken(String refreshTokenString) {
        return refreshTokenService.findByToken(refreshTokenString)
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {
                    String accessToken = jwtService.generateAccessToken(user.getEmail());
                    return new AuthResponse(
                            accessToken,
                            refreshTokenString,
                            "Bearer",
                            jwtService.getAccessTokenValidity()
                    );
                })
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));
    }
    public void logout(String email) {
        Users user = userRepository.findByEmail(email);
        if (user != null) {
            refreshTokenService.deleteByUser(user);
        }
    }
}
