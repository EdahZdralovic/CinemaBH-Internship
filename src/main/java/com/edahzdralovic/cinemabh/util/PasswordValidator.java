package com.edahzdralovic.cinemabh.util;

import static com.edahzdralovic.cinemabh.util.StringConstants.PASSWORD_REGEX;

public class PasswordValidator {
   public static boolean isValid(String password) {
      return password != null && password.matches(PASSWORD_REGEX);
   }
}

