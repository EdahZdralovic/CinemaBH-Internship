package com.edahzdralovic.cinemabh.dto.paymentDto;

import java.util.List;

public record SeatReservationRequest(
   Long projectionId,
   List<Long> seatIds
) {}