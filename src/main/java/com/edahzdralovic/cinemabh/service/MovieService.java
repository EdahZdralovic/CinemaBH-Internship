package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.dto.MovieFilterParams;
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
import org.springframework.web.bind.annotation.ModelAttribute;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import com.edahzdralovic.cinemabh.repository.specification.MovieSpecifications;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public PageImpl<MovieDto> getMoviesPlayingNow(Pageable pageable) {
       //minus 1 because it needs to show mvie playing today also
        Page<Movie> movies = movieRepository.findByProjectionStartBeforeAndProjectionEndAfter(LocalDate.now().minusDays(1), LocalDate.now(), pageable);
        List<MovieDto> dtoList = movies.stream()
                .map(movieMapper::toDto)
                .toList();

        return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
    }

    public PageImpl<MovieDto> getMoviesComingSoon(MovieFilterParams params, Pageable pageable) {
        if (params.isEmpty()) {
            Page<Movie> movies = movieRepository.findByProjectionStartAfter(LocalDate.now(), pageable);
            List<MovieDto> dtoList = movies.stream()
                    .map(movieMapper::toDto)
                    .toList();
            return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
        }

        String search = (params.q() == null || params.q().isBlank()) ? "" : params.q();
        LocalDate fromDate = params.fromDate();
        LocalDate toDate = params.toDate();
        Set<Long> genreIds = params.genreIds();


        Page<Movie> movies = movieRepository.findAll(
                MovieSpecifications.filter(
                        params.cityId(),
                        params.venueId(),
                        genreIds,
                        fromDate,
                        toDate,
                        search
                ),
                pageable
        );
        List<MovieDto> dtoList = movies.stream()
                .map(movieMapper::toDto)
                .toList();

        return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
    }
}
