package com.edahzdralovic.cinemabh.controller;


import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.dto.MovieFilterParams;
import com.edahzdralovic.cinemabh.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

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
            @ModelAttribute MovieFilterParams params,
            @PageableDefault(size = 12, sort = "projectionStart",  direction = Sort.Direction.DESC)
            Pageable pageable) {
        return movieService.getMoviesComingSoon(params,pageable);
    }

}
