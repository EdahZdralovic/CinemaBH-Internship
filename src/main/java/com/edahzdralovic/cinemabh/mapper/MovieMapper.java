package com.edahzdralovic.cinemabh.mapper;


import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.MovieGenre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    @Mapping(source = "movieGenres", target = "movieGenres")
    MovieDto toDto(Movie movie);

    //OVO MORA JER dto zanrove drzi kao string a movie kao klasu genre
    default List<String> mapGenres(List<MovieGenre> movieGenres) {
        if (movieGenres == null) return null;
        return movieGenres.stream()
                .map(mg -> mg.getGenre().getName())
                .toList();
    }
}
