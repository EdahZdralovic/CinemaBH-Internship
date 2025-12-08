package com.edahzdralovic.cinemabh.dto;

import com.edahzdralovic.cinemabh.model.enums.VerificationType;

public record VerifyDto(
    String email,
    String code,
    VerificationType type
){
}
