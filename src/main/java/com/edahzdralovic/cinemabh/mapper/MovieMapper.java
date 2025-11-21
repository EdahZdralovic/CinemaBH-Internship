package com.edahzdralovic.cinemabh.mapper;


import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.MovieGenre;
import com.edahzdralovic.cinemabh.model.Projection;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Mapper ( componentModel = "spring" )
public interface MovieMapper {

    @Mapping ( source = "movieGenres", target = "movieGenres" )
    @Mapping (
            source = "projection",
            target = "projectionTimes",
            qualifiedByName = "mapProjectionTimes"
    )
    MovieDto toDto(Movie movie, @Context LocalDate selectedDate);

    default List<String> mapGenres(List<MovieGenre> movieGenres) {
        if (movieGenres == null) return null;
        return movieGenres.stream()
                .map(mg -> mg.getGenre().getName())
                .toList();
    }

    @Named ( "mapProjectionTimes" )
    default List<LocalTime> mapProjectionTimes(List<Projection> projections, @Context LocalDate selectedDate) {
        if (projections == null || projections.isEmpty()) return List.of();
        if (selectedDate == null) return List.of(); // important for upcoming movies

        return projections.stream()
                .filter(p -> p.getDateOfProjection().toLocalDate().equals(selectedDate))
                .map(p -> p.getTimeOfProjection().toLocalTime())
                .distinct()
                .sorted()
                .toList();
    }
}

