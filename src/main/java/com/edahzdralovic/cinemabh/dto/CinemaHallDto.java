package com.edahzdralovic.cinemabh.dto;

public record CinemaHallDto(
   Long id,
   String name,
   Integer regularSeats,
   Integer vipSeats,
   Integer loveBoxSeats
) {
}
