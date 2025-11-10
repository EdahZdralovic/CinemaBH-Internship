package com.edahzdralovic.cinemabh.dto;

import com.edahzdralovic.cinemabh.model.CinemaHall;
import com.edahzdralovic.cinemabh.model.enums.PgRatingEnum;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public record MovieFilterDto(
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
        BigDecimal rottenTomatosRating,
        List<String> movieGenres,
        Long venueId,
        String venue,


        
){
}
