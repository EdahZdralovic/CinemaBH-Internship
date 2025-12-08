package com.edahzdralovic.cinemabh.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.Map;

import static com.edahzdralovic.cinemabh.util.StringConstants.*;

@RestControllerAdvice
public class GlobalExceptionHandler{

   @ExceptionHandler(ResponseStatusException.class)
   public ResponseEntity <?> handleHttpExceptions(ResponseStatusException ex){

      return ResponseEntity.status(ex.getStatusCode())
         .body(Map.of(
            TIMESTAMP, Instant.now(),
            ERROR, ex.getStatusCode().toString(),
            MESSAGE, ex.getReason()
         ));
   }

   @ExceptionHandler(Exception.class)
   public ResponseEntity <?> handleUnknownErrors(Exception ex){

      ex.printStackTrace();

      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
         .body(Map.of(
            TIMESTAMP, Instant.now(),
            ERROR, ERROR_INTERNAL,
            MESSAGE, UNEXPECTED_ERROR
         ));
   }
}


