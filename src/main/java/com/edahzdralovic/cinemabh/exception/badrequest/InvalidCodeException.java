package com.edahzdralovic.cinemabh.exception.badrequest;

import static com.edahzdralovic.cinemabh.util.StringConstants.INVALID_CODE;

public class InvalidCodeException extends BadRequestException {

   public InvalidCodeException() {
      super(INVALID_CODE);
   }
}
