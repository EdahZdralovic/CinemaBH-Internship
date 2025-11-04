package com.edahzdralovic.cinemabh.dto;

import java.security.Timestamp;
import java.util.List;

public record VenueDto(
        Long id,
        String name,
        String street,
        String phone,
        Timestamp createdAt,
        Timestamp updatedAt,
        Timestamp archivedAt,
        LocationDto location,
        List<CinemaHallDto> halls
) { }
