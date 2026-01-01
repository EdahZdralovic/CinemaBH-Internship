package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.venuesDto.CinemaHallDto;
import com.edahzdralovic.cinemabh.model.CinemaHall;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CinemaHallMapper {

   CinemaHallDto toDto(CinemaHall hall);
}
