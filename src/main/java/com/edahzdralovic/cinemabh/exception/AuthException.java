package com.edahzdralovic.cinemabh.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import static com.edahzdralovic.cinemabh.util.StringConstants.*;

public class AuthException {

   public static ResponseStatusException invalidCredentials() {
      return new ResponseStatusException(HttpStatus.UNAUTHORIZED, UNAUTHORIZED);
   }

   public static ResponseStatusException emailNotVerified() {
      return new ResponseStatusException(HttpStatus.FORBIDDEN, EMAIL_NOT_VERIFIED);
   }

   public static ResponseStatusException userAlreadyExists() {
      return new ResponseStatusException(HttpStatus.CONFLICT, USER_ALREADY_EXISTS);
   }

   public static ResponseStatusException userNotFound() {
      return new ResponseStatusException(HttpStatus.NOT_FOUND, USER_NOT_FOUND);
   }

   public static ResponseStatusException invalidCode() {
      return new ResponseStatusException(HttpStatus.BAD_REQUEST, INVALID_CREDENTIALS);
   }
   public static ResponseStatusException invalidRefreshToken() {
      return new ResponseStatusException(HttpStatus.UNAUTHORIZED, INVALID_REFRESH_TOKEN);
   }
   public static ResponseStatusException sessionExpired() {
      return new ResponseStatusException(HttpStatus.UNAUTHORIZED,SESSION_EXPIRED);
   }
}
