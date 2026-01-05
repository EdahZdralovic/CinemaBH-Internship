package com.edahzdralovic.cinemabh.exception.badrequest;
import static com.edahzdralovic.cinemabh.util.StringConstants.SESSION_EXPIRED;

public class SessionExpiredException extends BadRequestException {
   public SessionExpiredException() {
      super(SESSION_EXPIRED);
   }
}


