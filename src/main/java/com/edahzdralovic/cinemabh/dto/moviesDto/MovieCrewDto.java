package com.edahzdralovic.cinemabh.dto.moviesDto;


import com.edahzdralovic.cinemabh.model.enums.RoleEnum;

public record MovieCrewDto(
   String fullName,
   String characterName,
   RoleEnum role
) {}

