package com.edahzdralovic.cinemabh.dto.paymentDto;

import com.edahzdralovic.cinemabh.dto.moviesDto.MovieDto;
import com.edahzdralovic.cinemabh.dto.projectionDto.ProjectionInfoDto;
import com.edahzdralovic.cinemabh.dto.projectionDto.SeatStatusDto;
import com.edahzdralovic.cinemabh.dto.venuesDto.CinemaHallDto;

import java.util.List;
import java.util.UUID;

public record BuyTicketDto(
   Long bookingId,
   UUID sessionId,
   Long sessionExpiresAt,
   MovieDto movie,
   ProjectionInfoDto projection,
   CinemaHallDto hall,
   List<SeatStatusDto> seats
) {}
