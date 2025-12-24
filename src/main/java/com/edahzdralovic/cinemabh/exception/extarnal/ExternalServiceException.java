package com.edahzdralovic.cinemabh.exception.extarnal;

import com.edahzdralovic.cinemabh.exception.base.HttpException;
import org.springframework.http.HttpStatus;

public abstract class ExternalServiceException extends HttpException {
   protected ExternalServiceException(String message) {
      super(HttpStatus.SERVICE_UNAVAILABLE, message);
   }
}