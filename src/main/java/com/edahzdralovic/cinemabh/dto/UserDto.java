package com.edahzdralovic.cinemabh.dto;

import com.edahzdralovic.cinemabh.model.enums.UserRoleEnum;

public record UserDto(
        String email,
        String password) {
}


