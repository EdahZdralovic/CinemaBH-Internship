package com.edahzdralovic.cinemabh.dto.venuesDto;

public record CinemaHallDto(
   Long id,
   String name,
   Integer regularSeats,
   Integer vipSeats,
   Integer loveBoxSeats
) {
}
