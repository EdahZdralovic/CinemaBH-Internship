package com.edahzdralovic.cinemabh.util;

import static com.edahzdralovic.cinemabh.util.StringConstants.EMAIL_REGEX;

public class EmailValidator {
   public static boolean isValid(String email) {
      return email != null && email.matches(EMAIL_REGEX);
   }
}

