package com.edahzdralovic.cinemabh.exception.notfound;

import static com.edahzdralovic.cinemabh.util.StringConstants.PROJECTION_NOT_FOUND;
import static com.edahzdralovic.cinemabh.util.StringConstants.USER_NOT_FOUND;

public class ProjectionNotFoundException extends NotFoundException {

   public ProjectionNotFoundException() {
      super(PROJECTION_NOT_FOUND);
   }
}
