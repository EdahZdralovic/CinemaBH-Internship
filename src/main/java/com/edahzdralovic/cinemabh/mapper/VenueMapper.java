package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.VenueCardDto;
import com.edahzdralovic.cinemabh.dto.VenueDto;
import com.edahzdralovic.cinemabh.model.Venue;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
// this venue mapper is only for venue cards that are visible on homepage

@Mapper (componentModel = "spring")
public interface VenueMapper {
    @Mapping (source = "location", target = "location")
    @Mapping (source = "name", target = "title")
    VenueCardDto toVenueCardDto(Venue venue);


    VenueDto toVenueDto(Venue venue);
}
