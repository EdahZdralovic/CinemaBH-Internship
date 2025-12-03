package com.edahzdralovic.cinemabh.dto;

import com.edahzdralovic.cinemabh.model.enums.UserRoleEnum;

public record UsersDto(
        String email,
        String password) {
}
