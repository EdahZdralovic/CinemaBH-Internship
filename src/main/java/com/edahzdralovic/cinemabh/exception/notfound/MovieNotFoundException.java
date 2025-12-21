package com.edahzdralovic.cinemabh.exception.notfound;


import static com.edahzdralovic.cinemabh.util.StringConstants.MOVIE_NOT_FOUND;

public class MovieNotFoundException extends NotFoundException {

   public MovieNotFoundException() {
      super(MOVIE_NOT_FOUND);
   }
}
