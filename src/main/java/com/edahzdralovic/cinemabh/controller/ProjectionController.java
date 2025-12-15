package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.ProjectionDto;
import com.edahzdralovic.cinemabh.service.ProjectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/projections")
@RequiredArgsConstructor
public class ProjectionController{
   private final ProjectionService projectionService;

   @GetMapping("/times")
   public List <ProjectionDto> getProjectionTimes(
      @RequestParam(required = false) List <Long> cityId,
      @RequestParam(required = false) List <Long> venueId,
      @RequestParam(required = false) List <Long> genreIds,
      @RequestParam(required = false) String selectedDate
   ){
      return projectionService.getProjectionsTime(
         cityId,
         venueId,
         genreIds,
         selectedDate
      );
   }

   @GetMapping("/movie")
   public List<ProjectionDto> getProjectionsForMovie(
      @RequestParam Long movieId,
      @RequestParam(required = false) List<Long> cityId,
      @RequestParam(required = false) List<Long> venueId,
      @RequestParam(required = false) String selectedDate
   ) {
      return projectionService.getProjectionsForMovie(
         movieId,
         cityId,
         venueId,
         selectedDate
      );
   }

}
