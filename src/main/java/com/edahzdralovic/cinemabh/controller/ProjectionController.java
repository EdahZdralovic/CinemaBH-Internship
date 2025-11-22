package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.ProjectionDto;

import com.edahzdralovic.cinemabh.repository.ProjectionRepository;
import com.edahzdralovic.cinemabh.service.MovieService;
import com.edahzdralovic.cinemabh.service.ProjectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/projections")
@RequiredArgsConstructor
public class ProjectionController {

   private final ProjectionService projectionService;

    @GetMapping("/times")
    public List<ProjectionDto> getProjectionTimes(
            @RequestParam(required = false) List<Long> cityId,
            @RequestParam(required = false) List<Long> venueId,
            @RequestParam(required = false) List<Long> genreIds,
            @RequestParam(required = false) String selectedDate
    ) {
        LocalDate parsedDate = null;
        if (selectedDate != null && !selectedDate.isBlank()) {
            parsedDate = LocalDate.parse(selectedDate.trim());
        }

        return projectionService.getProjectionsTime(
                cityId,
                venueId,
                genreIds,
                parsedDate
        );
    }
}
