package com.edahzdralovic.cinemabh.util;

import jakarta.servlet.http.HttpServletRequest;

public class CookieUtils{

   public static String extractCookie(HttpServletRequest request, String name) {
      if (request.getCookies() == null) return null;

      for (jakarta.servlet.http.Cookie cookie : request.getCookies()) {
         if (cookie.getName().equals(name)) {
            return cookie.getValue();
         }
      }
      return null;
   }
}
