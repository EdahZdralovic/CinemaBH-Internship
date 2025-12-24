package com.edahzdralovic.cinemabh.exception.conflict;

import com.edahzdralovic.cinemabh.exception.base.HttpException;
import org.springframework.http.HttpStatus;

public abstract class ConflictException extends HttpException{

   protected ConflictException(String message){
      super(HttpStatus.CONFLICT, message);
   }
}

