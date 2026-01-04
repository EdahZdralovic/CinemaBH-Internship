package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.projectionDto.SeatReservationRequest;
import com.edahzdralovic.cinemabh.dto.projectionDto.ProjectionDto;
import com.edahzdralovic.cinemabh.dto.projectionDto.ProjectionSeatLayoutDto;
import com.edahzdralovic.cinemabh.security.UserPrincipal;
import com.edahzdralovic.cinemabh.service.ProjectionSeatService;
import com.edahzdralovic.cinemabh.service.ProjectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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


   @PostMapping("/{projectionId}/seats/reserve")
   public ResponseEntity<Long> reserveSeats(
      @PathVariable Long projectionId,
      @RequestBody SeatReservationRequest req,
      @AuthenticationPrincipal UserPrincipal principal
   ) {
      Long bookingId = projectionSeatService.reserveSeats(
         projectionId,
         req.seatIds(),
         principal.getId(),
         req.mode(),
         req.sessionId()
      );
      return ResponseEntity.ok(bookingId);
   }
}
