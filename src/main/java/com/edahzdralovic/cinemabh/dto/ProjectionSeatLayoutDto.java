package com.edahzdralovic.cinemabh.dto;


import java.time.LocalTime;
import java.util.Date;
import java.util.List;

public record ProjectionSeatLayoutDto(
   Long projectionId,
   Date projectionDate,
   LocalTime projectionTime,
   MovieSeatDto movie,
   VenueSeatDto venue,
   CinemaHallSeatDto hall,
   List<SeatStatusDto> seats
) {}
