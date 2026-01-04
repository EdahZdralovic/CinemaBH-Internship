package com.edahzdralovic.cinemabh.exception.badrequest;

import static com.edahzdralovic.cinemabh.util.StringConstants.SEATS_ALREADY_RESERVED;

public class SeatAlreadyReserved extends BadRequestException {
   public SeatAlreadyReserved() {super (SEATS_ALREADY_RESERVED);}
}
