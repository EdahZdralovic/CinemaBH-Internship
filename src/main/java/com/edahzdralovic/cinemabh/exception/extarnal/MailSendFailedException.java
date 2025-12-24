package com.edahzdralovic.cinemabh.exception.extarnal;

import static com.edahzdralovic.cinemabh.util.StringConstants.MAILER_FAILED;


public class MailSendFailedException extends ExternalServiceException {

   public MailSendFailedException() {
      super(MAILER_FAILED);
   }
}