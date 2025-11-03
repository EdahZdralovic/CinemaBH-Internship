package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.repository.MovieRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }
    public Page<MovieDto> getAllMoviesWithPagination(int page, int size) {
        List<Movie> movies = movieRepository.findAllMoviesWithGenres();

        List<MovieDto> dtoList = movies.stream().map(movie -> {
            List<String> genres = movie.getMovieGenres().stream()
                    .map(mg -> mg.getGenre())
                    .toList();

            return MovieDto.builder()
                    .id(movie.getId())
                    .title(movie.getTitle())
                    .language(movie.getLanguage())
                    .synopsis(movie.getSynopsis())
                    .duration(movie.getDuration())
                    .coverImageUrl(movie.getCoverImageUrl())
                    .projectionStart(movie.getProjectionStart())
                    .projectionEnd(movie.getProjectionEnd())
                    .pgRating(movie.getPgRating())
                    .imbdRating(movie.getImbdRating())
                    .rottenTometosRating(movie.getRottenTometosRating())
                    .genres(genres)
                    .build();
        }).toList();

        int start = Math.min(page * size, dtoList.size());
        int end = Math.min(start + size, dtoList.size());
        List<MovieDto> paged = dtoList.subList(start, end);

        return new PageImpl<>(paged, PageRequest.of(page, size), dtoList.size());
    }
}