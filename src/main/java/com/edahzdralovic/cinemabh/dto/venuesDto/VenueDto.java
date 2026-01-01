package com.edahzdralovic.cinemabh.dto.venuesDto;

import java.util.List;

public record VenueDto(
        Long id,
        String name,
        String street,
        String phone,
        String coverImageUrl,
        LocationDto location,
        List<CinemaHallDto> halls
) {
}
