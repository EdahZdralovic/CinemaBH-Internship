package com.edahzdralovic.cinemabh.dto;

public record ResetPasswordDto(
    String email,
    String newPassword ) {
}

