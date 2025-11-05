package com.edahzdralovic.cinemabh.dto;

import java.security.Timestamp;
import java.util.List;

public record VenueDto(
        Long id,
        String title,
        String street,
        String phone,
        Timestamp createdAt,
        Timestamp updatedAt,
        Timestamp archivedAt,
        String coverImageUrl,
        LocationDto location,
        List<CinemaHallDto> halls
) { }
