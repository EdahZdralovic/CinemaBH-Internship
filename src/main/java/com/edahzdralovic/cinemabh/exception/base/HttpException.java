package com.edahzdralovic.cinemabh.exception.base;

import org.springframework.http.HttpStatus;

public abstract class HttpException extends RuntimeException {
   private final HttpStatus status;
   private final String message;

   protected HttpException(HttpStatus status, String message) {
      super(message);
      this.status = status;
      this.message = message;
   }
   public HttpStatus getStatus() { return status; }
   @Override public String getMessage() { return message; }
}

