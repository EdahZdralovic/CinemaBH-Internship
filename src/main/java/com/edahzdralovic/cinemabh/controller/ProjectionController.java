package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.ProjectionDto;
import com.edahzdralovic.cinemabh.dto.ProjectionSeatLayoutDto;
import com.edahzdralovic.cinemabh.service.ProjectionSeatService;
import com.edahzdralovic.cinemabh.service.ProjectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projections")
@RequiredArgsConstructor
public class ProjectionController{
   private final ProjectionService projectionService;
   private final ProjectionSeatService projectionSeatService;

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

   @GetMapping("/{projectionId}/seats")
   public ProjectionSeatLayoutDto getSeatLayout(
      @PathVariable Long projectionId
   ) {
      return projectionSeatService.getSeatLayoutForProjection(projectionId);
   }

}
