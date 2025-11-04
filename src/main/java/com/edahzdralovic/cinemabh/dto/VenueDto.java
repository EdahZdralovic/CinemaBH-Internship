package com.edahzdralovic.cinemabh.dto;

import java.security.Timestamp;

public record VenueDto(
        Long id,
        String name,
        String street,
        String phone,
        Timestamp createdAt,
        Timestamp updatedAt,
        Timestamp archivedAt,
        LocationShortDto location,
        List<CinemaHallShortDto> halls
) {}