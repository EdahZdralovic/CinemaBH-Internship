package com.edahzdralovic.cinemabh.dto.moviesDto;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalTime;
import java.util.List;

public record MovieDetailsDto(
   Long id,
   String title,
   String language,
   String synopsis,
   Integer duration,
   String coverImageUrl,
   String pgRating,
   BigDecimal imdbRating,
   BigDecimal rottenTomatoesRating,
   List <String> genres,
   List <String> mediaPhotoUrls,
   String mediaVideoUrl,
   List <MovieCrewDto> crew,
   List <LocalTime> projectionTimes,
   Date projectionStart,
   Date projectionEnd
){}


