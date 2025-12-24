package com.edahzdralovic.cinemabh.exception.unauthorized;

import static com.edahzdralovic.cinemabh.util.StringConstants.INVALID_REFRESH_TOKEN;

public class InvalidRefreshTokenException extends UnauthorizedException {

   public InvalidRefreshTokenException() {
      super(INVALID_REFRESH_TOKEN);
   }
}

