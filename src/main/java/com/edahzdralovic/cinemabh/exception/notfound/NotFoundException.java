package com.edahzdralovic.cinemabh.exception.notfound;


import com.edahzdralovic.cinemabh.exception.base.HttpException;
import org.springframework.http.HttpStatus;

public abstract class NotFoundException extends HttpException {

   protected NotFoundException(String message) {
      super(HttpStatus.NOT_FOUND, message);
   }
}

