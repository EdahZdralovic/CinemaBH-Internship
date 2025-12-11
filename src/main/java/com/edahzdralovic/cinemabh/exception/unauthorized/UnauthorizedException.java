package com.edahzdralovic.cinemabh.exception.unauthorized;

import org.springframework.http.HttpStatus;

import com.edahzdralovic.cinemabh.exception.base.HttpException;
import org.springframework.http.HttpStatus;

public abstract class UnauthorizedException extends HttpException {

   protected UnauthorizedException(String message) {
      super(HttpStatus.UNAUTHORIZED, message);
   }
}

