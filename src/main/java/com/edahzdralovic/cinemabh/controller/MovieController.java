package com.edahzdralovic.cinemabh.controller;


import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public Page<MovieDto> getMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "4") int size
    ) {
        return movieService.getAllMoviesWithPagination(page, size);
    }
}
