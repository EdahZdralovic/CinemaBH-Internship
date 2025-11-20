package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.GenreDto;
import com.edahzdralovic.cinemabh.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
@RequiredArgsConstructor
public class GenreController {
    private final GenreService genreService;

    @GetMapping
    public List<GenreDto> getAll() {
        return genreService.getAll();
    }

  @GetMapping("/by-venues/upcoming")
  public List<GenreDto> getGenresByVenues(@RequestParam(required = false) List<Long> venueIds) {
      return genreService.getGenresByVenuesUpcoming(venueIds);
  }
}