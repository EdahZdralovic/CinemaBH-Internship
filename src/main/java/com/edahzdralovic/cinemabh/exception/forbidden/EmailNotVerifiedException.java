package com.edahzdralovic.cinemabh.exception.forbidden;


import static com.edahzdralovic.cinemabh.util.StringConstants.EMAIL_NOT_VERIFIED;

public class EmailNotVerifiedException extends ForbiddenException {

   public EmailNotVerifiedException() {
      super(EMAIL_NOT_VERIFIED);
   }
}