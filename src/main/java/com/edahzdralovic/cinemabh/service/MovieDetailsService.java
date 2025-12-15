package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.MovieDetailsDto;
import com.edahzdralovic.cinemabh.mapper.MovieDetailsMapper;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MovieDetailsService {

   private final MovieRepository movieRepository;
   private final MovieDetailsMapper mapper;

   public MovieDetailsDto getMovieDetails(Long id) {

      Movie movie = movieRepository.findMovieDetails(id)
         .orElseThrow(() -> new RuntimeException("Movie not found"));

      return mapper.toDto(movie);
   }

}
