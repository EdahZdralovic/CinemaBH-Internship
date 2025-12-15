package com.edahzdralovic.cinemabh.dto;


import com.edahzdralovic.cinemabh.model.enums.RoleEnum;

public record MovieCrewDto(
   String fullName,
   String characterName,
   RoleEnum role
) {}

