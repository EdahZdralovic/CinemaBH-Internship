package com.edahzdralovic.cinemabh.util;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseCookie;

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

   public static ResponseCookie clearCookie(
      String name,
      boolean secure
   ) {
      return ResponseCookie.from(name, "")
         .httpOnly(true)
         .secure(secure)
         .sameSite(secure ? "None" : "Lax")
         .path("/")
         .maxAge(0)
         .build();
   }

   public static ResponseCookie buildCookie(
      String name,
      String value,
      long maxAge,
      boolean secure
   ) {
      return ResponseCookie.from(name, value)
         .httpOnly(true)
         .secure(secure)
         .sameSite(secure ? "None" : "Lax")
         .path("/")
         .maxAge(maxAge)
         .build();
   }
}
