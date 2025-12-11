package com.edahzdralovic.cinemabh.exception.internal;

import static com.edahzdralovic.cinemabh.util.StringConstants.MAILER_FAILED;

public class MailSendFailedException extends InternalServerException {

   public MailSendFailedException() {
      super(MAILER_FAILED);
   }
}

