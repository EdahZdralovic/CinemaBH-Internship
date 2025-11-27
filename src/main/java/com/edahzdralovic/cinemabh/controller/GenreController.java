package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.GenreDto;
import com.edahzdralovic.cinemabh.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping ( "/api/genres" )
@RequiredArgsConstructor
public class GenreController {
    private final GenreService genreService;

    @GetMapping
    public List<GenreDto> getAll() {
        return genreService.getAll();
    }

    @GetMapping ( "/by-venues/upcoming" )
    public List<GenreDto> getGenresByVenues(@RequestParam ( required = false ) List<Long> venueIds) {
        return genreService.getGenresByVenuesUpcoming(venueIds);
    }

    @GetMapping("/by-day")
    public List<GenreDto> getGenresByDay(
            @RequestParam(required = false) String selectedDate,
            @RequestParam(required = false) List<Long> venueIds,
            @RequestParam(required = false) List<Long> cityIds,
            @RequestParam(required = false) String projectionTimes
    ) {
        List<LocalTime> times = null;

        if (projectionTimes != null && !projectionTimes.trim().isEmpty()) {
            times = Arrays.stream(projectionTimes.split(","))
                    .map(String::trim)
                    .map(LocalTime::parse)
                    .toList();
        }


        return genreService.getGenresByDay(selectedDate, venueIds, cityIds, times);
    }

}