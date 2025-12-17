package com.edahzdralovic.cinemabh.exception.badrequest;

import static com.edahzdralovic.cinemabh.util.StringConstants.EMAIL_NOT_VALID;

public class InvalidEmailException extends BadRequestException {

   public InvalidEmailException() {
      super(EMAIL_NOT_VALID);
   }
}
