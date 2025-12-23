package com.edahzdralovic.cinemabh.dto;

import java.time.LocalDate;

public record ProjectionInfoDto(
   Long id,
   LocalDate date,
   String time,
   String venueName,
   String venueAddress,
   String hallName
) {}


