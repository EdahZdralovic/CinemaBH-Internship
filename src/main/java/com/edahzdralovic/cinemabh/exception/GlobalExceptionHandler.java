package com.edahzdralovic.cinemabh.exception;

import com.edahzdralovic.cinemabh.exception.base.HttpException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

   @ExceptionHandler(HttpException.class)
   public ResponseEntity<?> handle(HttpException ex) {

      return ResponseEntity
         .status(ex.getStatus())
         .body(Map.of("message", ex.getMessage()));
   }
}
