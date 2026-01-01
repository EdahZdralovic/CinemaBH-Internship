package com.edahzdralovic.cinemabh.dto.authDto;

public record AuthResponse(
   String accessToken,
   String refreshToken
) {}

