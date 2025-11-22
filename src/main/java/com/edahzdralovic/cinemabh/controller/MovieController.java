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
            @ModelAttribute MovieFilterParams params,
            @PageableDefault(page = 0, size = 4, sort = "projectionStart", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return movieService.getMoviesPlayingNow(params,pageable);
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
            @RequestParam(required=false) List<Long> cityId,
            @RequestParam(required=false) List<Long> venueId,
            @RequestParam(required=false) List<Long> genreIds,
            @RequestParam(required=false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam(required=false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam(required=false) String q,
            @RequestParam(required=false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate selectedDate,
            @PageableDefault(size = 12, sort = "projectionEnd",  direction = Sort.Direction.DESC)
            Pageable pageable) {

        Set<Long> genres =
                (genreIds == null || genreIds.isEmpty()) ? null : new HashSet<>(genreIds);
        Set<Long> venues =
                (venueId == null || venueId.isEmpty()) ? null : new HashSet<>(venueId);
        Set<Long> cities =
                (cityId== null || cityId.isEmpty()) ? null : new HashSet<>(cityId);

        MovieFilterParams params = new MovieFilterParams(
                cities,
                venues,
                genres,
                fromDate,
                toDate,
                q,
                null,
                null
        );
        return movieService.getMoviesComingSoon(params,pageable);
    }

}
