package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.GenreDto;
import com.edahzdralovic.cinemabh.mapper.GenreMapper;
import com.edahzdralovic.cinemabh.repository.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {
  private final GenreRepository genreRepository;
  private final GenreMapper genreMapper;

  public List<GenreDto> getAll() {
    return genreRepository.findAll()
      .stream().map(genreMapper::toDto).toList();
  }

  public List<GenreDto> getGenresByVenuesUpcoming(List<Long> venueIds) {
    if (venueIds == null || venueIds.isEmpty()) {
      return genreRepository.findAll()
        .stream().map(genreMapper::toDto).toList();
    } else {
      return genreRepository.findUpcomingMoviesByVenues(venueIds)
        .stream().map(genreMapper::toDto).toList();
    }
  }
}