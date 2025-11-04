package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.VenueSmallDto;
import com.edahzdralovic.cinemabh.model.Venue;
import org.xmlunit.util.Mapper;

@Mapper(componentModel = "spring")
public interface VenueMapper {
    //u sustini je li tako da mogu u jednom maperu vise dtova konvertovati
    // jer im dam varijable pa mogu ih zvati iz istog
    VenueSmallDto toVenueSmallDto(Venue venue);
}
