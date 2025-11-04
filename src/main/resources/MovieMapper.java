package com.edahzdralovic.cinemabh.mapper;


import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.MovieGenre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;


@Mapper(componentModel = "spring")
public interface MovieMapper {

    //@Mapping(target = "genres", source = "movieGenres") - ovako je bilo ali mi nije htjelo
    // i onda sam skontao nakon sat da je movieGenres niz tipova genre a genres je niz tipova string
    @Mapping(target = "genres", source = "movieGenres")
    MovieDto toDto(Movie movie);


    // ovo pretvara u string
    default List<String> mapMovieGenresToStrings(List<MovieGenre> movieGenres) {
        if (movieGenres == null) return null;
        return movieGenres.stream()
                .map(mg -> mg.getGenre().getName()) // ili getGenreName() – zavisi od tvoje klase Genre
                .collect(Collectors.toList());
    }
}