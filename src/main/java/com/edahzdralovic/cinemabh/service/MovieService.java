package com.edahzdralovic.cinemabh.service;


import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }
    public Page<MovieDto> getAllMovies(int page, int size) {
        Page<Movie> movies = movieRepository.findAll(PageRequest.of(page, size));
        return movies.map(this::convertToDto);
    }

    private MovieDto convertToDto(Movie movie) {
        MovieDto dto = new MovieDto();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setLanguage(movie.getLanguage());
        dto.setSynopsis(movie.getSynopsis());
        dto.setDuration(movie.getDuration());
        dto.setCoverImageUrl(movie.getCoverImageUrl());
        dto.setPgRating(movie.getPgRating());
        dto.setImbdRating(movie.getImbdRating());
        dto.setProjectionStart(movie.getProjectionStart());
        dto.setProjectionEnd(movie.getProjectionEnd());
        return dto;
    }
}