package com.edahzdralovic.cinemabh.exception.base;

import lombok.Getter;
import org.springframework.http.HttpStatus;

public abstract class HttpException extends RuntimeException {

   @Getter
   private final HttpStatus status;

   private final String message;

   protected HttpException(HttpStatus status, String message) {
      super(message);
      this.status = status;
      this.message = message;
   }

   @Override
   public String getMessage() { return message; }
}

