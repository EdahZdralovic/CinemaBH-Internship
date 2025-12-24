package com.edahzdralovic.cinemabh.exception.badrequest;

import static com.edahzdralovic.cinemabh.util.StringConstants.PASSWORD_NOT_VALID;

public class InvalidPasswordException extends BadRequestException {
   public InvalidPasswordException() {
      super(PASSWORD_NOT_VALID);
   }
}
