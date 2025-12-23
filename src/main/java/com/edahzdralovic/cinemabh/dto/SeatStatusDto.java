package com.edahzdralovic.cinemabh.dto;

import com.edahzdralovic.cinemabh.model.SeatType;
import com.edahzdralovic.cinemabh.model.enums.SeatAvailability;
import com.edahzdralovic.cinemabh.model.enums.SeatTypeEnum;

public record SeatStatusDto(
   Long id,
   String row,
   Integer column,
   SeatTypeEnum type,
   SeatAvailability availability
) {}


