package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.venuesDto.LocationDto;
import com.edahzdralovic.cinemabh.model.Location;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LocationMapper{

   @Mapping(source = "city", target = "name")
   LocationDto toDto(Location l);
}
