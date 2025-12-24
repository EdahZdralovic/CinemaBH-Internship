package com.edahzdralovic.cinemabh.dto;

public record AuthRequestDto(
   String email,
   String password,
   boolean rememberMe
) {
}
