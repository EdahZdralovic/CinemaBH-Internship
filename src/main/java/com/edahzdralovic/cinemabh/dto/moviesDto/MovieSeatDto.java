package com.edahzdralovic.cinemabh.dto.moviesDto;

import com.edahzdralovic.cinemabh.model.enums.PgRatingEnum;

public record MovieSeatDto(
   Long id,
   String title,
   Integer duration,
   PgRatingEnum pgRating,
   String coverImageUrl
) {}
