package com.edahzdralovic.cinemabh.dto.projectionDto;

import com.edahzdralovic.cinemabh.model.enums.ReservationModeEnum;

import java.util.List;
import java.util.UUID;

public record SeatReservationRequest(
   Long projectionId,
   List<Long> seatIds,
   ReservationModeEnum mode,
   UUID sessionId
) {}
