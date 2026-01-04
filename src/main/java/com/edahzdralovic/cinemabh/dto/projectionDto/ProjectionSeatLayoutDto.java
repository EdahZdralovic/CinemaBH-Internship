package com.edahzdralovic.cinemabh.dto.projectionDto;


import com.edahzdralovic.cinemabh.dto.moviesDto.MovieSeatDto;
import com.edahzdralovic.cinemabh.dto.venuesDto.CinemaHallSeatDto;
import com.edahzdralovic.cinemabh.dto.venuesDto.VenueSeatDto;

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
