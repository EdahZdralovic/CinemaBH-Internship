package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.VenueCardDto;

import com.edahzdralovic.cinemabh.model.Venue;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VenueMapper {
   @Mapping(source = "name", target = "title")
   VenueCardDto toVenueCardDto(Venue venue);
}
