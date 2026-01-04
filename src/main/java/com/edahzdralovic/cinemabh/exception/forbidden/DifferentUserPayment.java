package com.edahzdralovic.cinemabh.exception.forbidden;

import static com.edahzdralovic.cinemabh.util.StringConstants.NOT_SAME_USER_PAYMENT;

public class DifferentUserPayment extends ForbiddenException {
   public DifferentUserPayment(){super(NOT_SAME_USER_PAYMENT);
   }
}
