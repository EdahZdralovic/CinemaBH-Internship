package com.edahzdralovic.cinemabh.dto;

import com.edahzdralovic.cinemabh.model.enums.PgRatingEnum;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalTime;
import java.util.List;

public record MovieDto(
        Long id,
        String title,
        String language,
        String synopsis,
        Integer duration,
        String coverImageUrl,
        Date projectionStart,
        Date projectionEnd,
        PgRatingEnum pgRating,
        BigDecimal imbdRating,
        BigDecimal rottenTomatoesRating,
        List <String> movieGenres,
        List <LocalTime> projectionTimes,
        Date selectedDate
) {
}

