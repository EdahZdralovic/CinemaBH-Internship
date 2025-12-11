package com.edahzdralovic.cinemabh.exception.unauthorized;

import static com.edahzdralovic.cinemabh.util.StringConstants.SESSION_EXPIRED;

public class SessionExpiredException extends UnauthorizedException {

   public SessionExpiredException() {
      super(SESSION_EXPIRED);
   }
}
