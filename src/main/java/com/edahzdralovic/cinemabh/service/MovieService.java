package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.MovieGenre;
import com.edahzdralovic.cinemabh.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor //e ovo je top
public class MovieService {
    private final MovieRepository movieRepository;

    public PageImpl<MovieDto> getAllMoviesWithPagination(int page, int size) {
        Page<Movie> movies = movieRepository.findAll(PageRequest.of(page, size));

        List<MovieDto> dtoList = movies.stream().map(movie -> {
            List<String> genres = movie.getMovieGenres().stream()
                    .map(movieGenre -> movieGenre.getGenre().getName())// cool
                    .toList();

            return new MovieDto(
                    movie.getId(),
                    movie.getTitle(),
                    movie.getLanguage(),
                    movie.getSynopsis(),
                    movie.getDuration(),
                    movie.getCoverImageUrl(),
                    movie.getProjectionStart(),
                    movie.getProjectionEnd(),
                    movie.getPgRating(),
                    movie.getImbdRating(),
                    movie.getRottenTomatosRating(),
                    genres
            );
        }).toList();

        return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
    }
}
