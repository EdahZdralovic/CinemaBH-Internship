package com.edahzdralovic.cinemabh.dto;

import com.edahzdralovic.cinemabh.model.MovieGenre;
import com.edahzdralovic.cinemabh.model.Projection;
import com.edahzdralovic.cinemabh.model.enums.PgRatingEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.mapstruct.Mapper;
import org.springframework.cglib.core.Local;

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
        List<String> movieGenres,
        List<LocalTime> projectionTimes,
        Date selectedDate
) {}

