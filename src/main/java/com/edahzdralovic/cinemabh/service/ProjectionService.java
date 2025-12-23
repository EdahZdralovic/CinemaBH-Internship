package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.*;
import com.edahzdralovic.cinemabh.exception.notfound.ProjectionNotFoundException;
import com.edahzdralovic.cinemabh.mapper.ProjectionMapper;
import com.edahzdralovic.cinemabh.mapper.SeatStatusMapper;
import com.edahzdralovic.cinemabh.model.CinemaHall;
import com.edahzdralovic.cinemabh.model.Projection;
import com.edahzdralovic.cinemabh.model.Seat;
import com.edahzdralovic.cinemabh.model.Ticket;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.model.enums.SeatAvailability;
import com.edahzdralovic.cinemabh.repository.ProjectionRepository;
import com.edahzdralovic.cinemabh.repository.SeatRepository;
import com.edahzdralovic.cinemabh.repository.TicketRepository;
import com.edahzdralovic.cinemabh.repository.specification.ProjectionSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectionService{
   private final ProjectionRepository projectionRepository;
   private final ProjectionMapper projectionMapper;

   public List <ProjectionDto> getProjectionsTime(
      List <Long> cityIds,
      List <Long> venueIds,
      List <Long> genreIds,
      String selectedDate
   ){
      LocalDate sd = parseDate(selectedDate);
      var spec = ProjectionSpecifications.filtered(
         cityIds,
         venueIds,
         genreIds,
         sd
      );

      var list = projectionRepository.findAll(spec).stream()
         .map(projectionMapper::toDto)
         .toList();

      return list.stream()
         .collect(Collectors.toMap(
            ProjectionDto::name,
            dto -> dto,
            (a, b) -> a,
            LinkedHashMap::new
         ))
         .values().stream()
         .sorted(Comparator.comparing(ProjectionDto::name))
         .toList();
   }

   public List<ProjectionDto> getProjectionsForMovie(
      Long movieId,
      List<Long> cityIds,
      List<Long> venueIds,
      String selectedDate
   ) {
      LocalDate sd = parseDate(selectedDate);
      var spec = ProjectionSpecifications.filteredForMovieDetails(
         movieId,
         cityIds,
         venueIds,
         sd
      );

      var list = projectionRepository.findAll(spec).stream()
         .map(projectionMapper::toDto)
         .toList();

      return list.stream()
         .collect(Collectors.toMap(
            ProjectionDto::name,
            dto -> dto,
            (a, b) -> a,
            LinkedHashMap::new
         ))
         .values().stream()
         .sorted(Comparator.comparing(ProjectionDto::name))
         .toList();
   }


   //helpers from here to bottom
   private LocalDate parseDate(String value){
      if(value == null || value.isBlank()) return null;
      return LocalDate.parse(value.trim());
   }
}
