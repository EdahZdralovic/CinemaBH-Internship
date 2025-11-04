package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.mapper.MovieMapper;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.MovieGenre;
import com.edahzdralovic.cinemabh.repository.MovieRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;
    LocalDate today = LocalDate.now(); //vraca kao u bazi npr. 2025-11-01

    public PageImpl<MovieDto> getMoviesPlayingNow(Pageable pageable) {
        Page<Movie> movies = movieRepository.findByProjectionStartBeforeAndProjectionEndAfter(today, today, pageable);

        List<MovieDto> dtoList = movies.stream()
                .map(movieMapper::toDto)
                .toList();

        return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
    }

    public PageImpl<MovieDto> getMoviesComingSoon(Pageable pageable) {
        Page<Movie> movies = movieRepository.findByProjectionStartAfter(today, pageable);

        List<MovieDto> dtoList = movies.stream()
                .map(movieMapper::toDto)
                .toList();

        return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
    }
}
