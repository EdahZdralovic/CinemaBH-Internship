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

import java.util.*;

import static jdk.internal.jrtfs.JrtFileAttributeView.AttrID.size;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public PageImpl<MovieDto> getAllMoviesWithPagination(Pageable pageable) {
        Page<Movie> movies = movieRepository.findAll(pageable);

        List<MovieDto> dtoList = movies.stream()
                .map(movieMapper::toDto)
                .toList();

        return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
    }
}
