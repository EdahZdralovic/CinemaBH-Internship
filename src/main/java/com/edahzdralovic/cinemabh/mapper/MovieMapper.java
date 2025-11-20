package com.edahzdralovic.cinemabh.mapper;


import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.MovieGenre;
import com.edahzdralovic.cinemabh.model.Projection;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    @Mapping(source = "movieGenres", target = "movieGenres")
    @Mapping(source = "projection", target = "projectionTimes")
    MovieDto toDto(Movie movie);

    default List<String> mapGenres(List<MovieGenre> movieGenres) {
        if (movieGenres == null) return null;
        return movieGenres.stream()
                .map(mg -> mg.getGenre().getName())
                .toList();
    }
    default List<LocalTime> map(List<Projection> projections) {
        LocalDate today = LocalDate.now();
        return projections.stream()
                .filter(p -> p.getDateOfProjection().toLocalDate().equals(today))
                .map(p -> p.getTimeOfProjection().toLocalTime())
                .sorted()
                .toList();
    }

}
