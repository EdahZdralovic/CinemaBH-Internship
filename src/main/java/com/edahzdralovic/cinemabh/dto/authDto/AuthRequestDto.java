package com.edahzdralovic.cinemabh.dto.authDto;

public record AuthRequestDto(
   String email,
   String password,
   boolean rememberMe
) {
}
