package com.edahzdralovic.cinemabh.exception.conflict;

import org.apache.coyote.BadRequestException;

import static com.edahzdralovic.cinemabh.util.StringConstants.USER_NOT_FOUND;

public class UserNotVerified extends BadRequestException{
   public UserNotVerified(){
      super (USER_NOT_FOUND);
   }
}
