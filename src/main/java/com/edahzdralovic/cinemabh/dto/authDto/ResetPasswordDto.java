package com.edahzdralovic.cinemabh.dto.authDto;

public record ResetPasswordDto(
    String email,
    String newPassword ) {
}

