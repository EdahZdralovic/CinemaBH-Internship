package com.edahzdralovic.cinemabh.exception.badrequest;

import static com.edahzdralovic.cinemabh.util.StringConstants.BOOKING_HAS_NO_TICKETS;

public class BookingHasNoTickets extends BadRequestException {
   public BookingHasNoTickets() {super (BOOKING_HAS_NO_TICKETS);}
}
