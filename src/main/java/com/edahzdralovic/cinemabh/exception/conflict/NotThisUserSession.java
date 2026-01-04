package com.edahzdralovic.cinemabh.exception.conflict;

import static com.edahzdralovic.cinemabh.util.StringConstants.SESSION_USER_MISMATCH;

public class NotThisUserSession extends ConflictException {
   public NotThisUserSession(){
      super(SESSION_USER_MISMATCH);
   }
}
