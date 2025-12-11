package com.edahzdralovic.cinemabh.exception.badrequest;

import static com.edahzdralovic.cinemabh.util.StringConstants.INVALID_CREDENTIALS;

public class InvalidCredentialsException extends BadRequestException {

   public InvalidCredentialsException() {
      super(INVALID_CREDENTIALS);
   }
}
