package com.edahzdralovic.cinemabh.dto;

public record AuthResponse(
    String accessToken,
    String refreshToken,
    long expiresAt
) {
  public AuthResponse(String accessToken, String refreshToken) {
    this( accessToken, refreshToken, 10000 ); //10min duration of token
  }
}

