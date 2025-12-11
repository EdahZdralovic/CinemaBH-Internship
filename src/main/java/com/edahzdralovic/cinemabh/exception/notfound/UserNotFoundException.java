package com.edahzdralovic.cinemabh.exception.notfound;

import static com.edahzdralovic.cinemabh.util.StringConstants.USER_NOT_FOUND;

public class UserNotFoundException extends NotFoundException {

   public UserNotFoundException() {
      super(USER_NOT_FOUND);
   }
}

