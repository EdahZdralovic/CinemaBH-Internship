package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.dto.MovieFilterParams;
import com.edahzdralovic.cinemabh.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.util.Set;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping("/currently-showing")
    public Page<MovieDto> getMoviesPlayingNow(
            @PageableDefault(page = 0, size = 4, sort = "projectionStart", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return movieService.getMoviesPlayingNow(pageable);
    }
    @GetMapping("/upcoming")
    public Page<MovieDto> getMoviesComingSoon(
            @ModelAttribute MovieFilterParams params,
            @PageableDefault(page = 0, size = 4, sort = "projectionStart", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return movieService.getMoviesComingSoon(params,pageable);
    }

    @GetMapping("/upcoming/filter")
    public Page<MovieDto> getMoviesComingSoonWithFilters(
            @RequestParam(required=false) Long cityId,
            @RequestParam(required=false) Long venueId,
            @RequestParam(required=false) List<Long> genreIds,
            @RequestParam(required=false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam(required=false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam(required=false) String q,
            @PageableDefault(size = 12, sort = "projectionEnd",  direction = Sort.Direction.DESC)
            Pageable pageable) {

        Set<Long> genres =
                (genreIds == null || genreIds.isEmpty()) ? null : new HashSet<>(genreIds);

        MovieFilterParams params = new MovieFilterParams(
                cityId,
                venueId,
                genres,
                fromDate,
                toDate,
                q
        );
        System.out.println("BACKEND fromDate = " + fromDate);
        System.out.println("BACKEND toDate = " + toDate);
        return movieService.getMoviesComingSoon(params,pageable);
    }

}
