package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.MovieDetailsDto;
import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.dto.MovieFilterParams;
import com.edahzdralovic.cinemabh.service.MovieDetailsService;
import com.edahzdralovic.cinemabh.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController{
   private final MovieService movieService;
   private final MovieDetailsService movieDetailsService;

   @GetMapping("/currently-showing")
   public Page <MovieDto> getMoviesPlayingNow(
      @ModelAttribute MovieFilterParams params,
      @PageableDefault(
         page = 0,
         size = 4,
         sort = "projectionStart",
         direction = Sort.Direction.DESC
      )
      Pageable pageable
   ){
      return movieService.getMoviesPlayingNow(params, pageable);
   }

   @GetMapping("/upcoming")
   public Page <MovieDto> getMoviesComingSoon(
      @ModelAttribute MovieFilterParams params,
      @PageableDefault(
         page = 0,
         size = 4,
         sort = "projectionStart",
         direction = Sort.Direction.DESC
      )
      Pageable pageable
   ){
      return movieService.getMoviesComingSoon(params, pageable);
   }

   @GetMapping("/upcoming/filter")
   public Page <MovieDto> getMoviesComingSoonWithFilters(
      @RequestParam(required = false) List <Long> cityId,
      @RequestParam(required = false) List <Long> venueId,
      @RequestParam(required = false) List <Long> genreIds,

      @RequestParam(required = false)
      @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
      LocalDate fromDate,

      @RequestParam(required = false)
      @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
      LocalDate toDate,

      @RequestParam(required = false)
      String q,

      @PageableDefault(
         size = 12,
         sort = "projectionEnd",
         direction = Sort.Direction.DESC
      )
      Pageable pageable
   ){
      return movieService.getMoviesComingSoonWithFilters(
         cityId,
         venueId,
         genreIds,
         fromDate,
         toDate,
         q,
         pageable
      );
   }

   @GetMapping("/details/{id}")
   public ResponseEntity<MovieDetailsDto> getMovie(@PathVariable Long id) {
      return ResponseEntity.ok(movieDetailsService.getMovieDetails(id));
   }
}

