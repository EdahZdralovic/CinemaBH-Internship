package com.edahzdralovic.cinemabh.exception.internal;

import com.edahzdralovic.cinemabh.exception.base.HttpException;
import org.springframework.http.HttpStatus;

public abstract class InternalServerException extends HttpException {

   protected InternalServerException(String message) {
      super(HttpStatus.INTERNAL_SERVER_ERROR, message);
   }
}
