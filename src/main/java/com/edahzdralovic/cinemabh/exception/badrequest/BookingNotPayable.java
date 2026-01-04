package com.edahzdralovic.cinemabh.exception.badrequest;

import static com.edahzdralovic.cinemabh.util.StringConstants.BOOKING_NOT_PAYABLE;

public class BookingNotPayable extends BadRequestException {
   public BookingNotPayable(){
      super(BOOKING_NOT_PAYABLE);
   }
}
