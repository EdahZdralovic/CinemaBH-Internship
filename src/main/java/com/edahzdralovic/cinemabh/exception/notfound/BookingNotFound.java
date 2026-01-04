package com.edahzdralovic.cinemabh.exception.notfound;

import static com.edahzdralovic.cinemabh.util.StringConstants.BOOKING_NOT_FOUND;

public class BookingNotFound extends NotFoundException{

   public BookingNotFound() {super(BOOKING_NOT_FOUND);}

}
