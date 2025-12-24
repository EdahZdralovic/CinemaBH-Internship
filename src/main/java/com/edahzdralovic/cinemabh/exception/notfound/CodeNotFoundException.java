package com.edahzdralovic.cinemabh.exception.notfound;

import static com.edahzdralovic.cinemabh.util.StringConstants.CODE_NOT_FOUND;

public class CodeNotFoundException extends NotFoundException {

   public CodeNotFoundException() {
      super(CODE_NOT_FOUND);
   }
}

