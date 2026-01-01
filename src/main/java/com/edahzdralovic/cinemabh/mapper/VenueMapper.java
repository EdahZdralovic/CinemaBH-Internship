package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.venuesDto.VenueCardDto;
import com.edahzdralovic.cinemabh.dto.venuesDto.VenueDto;
import com.edahzdralovic.cinemabh.model.Venue;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VenueMapper{
   @Mapping(source = "location", target = "location")
   @Mapping(source = "name", target = "title")
   VenueCardDto toVenueCardDto(Venue venue);

   VenueDto toVenueDto(Venue venue);
}
