package com.edahzdralovic.cinemabh.exception.forbidden;

import com.edahzdralovic.cinemabh.exception.base.HttpException;
import org.springframework.http.HttpStatus;

public abstract class ForbiddenException extends HttpException {

   protected ForbiddenException(String message) {
      super(HttpStatus.FORBIDDEN, message);
   }
}
