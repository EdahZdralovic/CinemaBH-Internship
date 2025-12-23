package com.edahzdralovic.cinemabh.dto;

import java.util.List;

public record BuyTicketDto(
   MovieDto movie,
   ProjectionInfoDto projection,
   CinemaHallDto hall,
   List <SeatStatusDto> seats
) {}


