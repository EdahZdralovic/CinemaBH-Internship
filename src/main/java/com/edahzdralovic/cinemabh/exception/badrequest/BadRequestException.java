package com.edahzdralovic.cinemabh.exception.badrequest;

import com.edahzdralovic.cinemabh.exception.base.HttpException;
import org.springframework.http.HttpStatus;

public abstract class BadRequestException extends HttpException {

   protected BadRequestException(String message) {
      super(HttpStatus.BAD_REQUEST, message);
   }
}

