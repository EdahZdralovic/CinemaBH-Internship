package com.edahzdralovic.cinemabh.exception.conflict;

import static com.edahzdralovic.cinemabh.util.StringConstants.USER_ALREADY_EXISTS;

public class UserAlreadyExistsException extends ConflictException {

   public UserAlreadyExistsException() {
      super(USER_ALREADY_EXISTS);
   }
}