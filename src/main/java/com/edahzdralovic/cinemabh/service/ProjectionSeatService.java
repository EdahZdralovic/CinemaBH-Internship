package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.*;
import com.edahzdralovic.cinemabh.exception.notfound.ProjectionNotFoundException;
import com.edahzdralovic.cinemabh.mapper.SeatStatusMapper;
import com.edahzdralovic.cinemabh.model.*;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.model.enums.SeatAvailability;
import com.edahzdralovic.cinemabh.repository.ProjectionRepository;
import com.edahzdralovic.cinemabh.repository.SeatRepository;
import com.edahzdralovic.cinemabh.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectionSeatService{

   private final ProjectionRepository projectionRepository;
   private final SeatRepository seatRepository;
   private final TicketRepository ticketRepository;
   private final SeatStatusMapper seatStatusMapper;

   public ProjectionSeatLayoutDto getSeatLayoutForProjection(Long projectionId){

      Projection projection = projectionRepository.findById(projectionId)
         .orElseThrow(ProjectionNotFoundException::new);

      Movie movie = projection.getMovie();
      CinemaHall hall = projection.getCinemaHall();
      Venue venue = hall.getVenue();

      List <Seat> seats = seatRepository.findByHallId(hall.getId());
      List <Ticket> tickets = ticketRepository.findByProjectionId(projectionId);

      Map <Long, BookingStatusEnum> seatStatusMap =
         tickets.stream().collect(Collectors.toMap(
            t -> t.getSeat().getId(),
            t -> t.getBooking().getStatus(),
            (a, b) -> a
         ));

      List <SeatStatusDto> seatDtos = seats.stream()
         .map(seat -> {
            BookingStatusEnum status = seatStatusMap.get(seat.getId());

            SeatAvailability availability =
               status == BookingStatusEnum.PAID ? SeatAvailability.SOLD :
                  status == BookingStatusEnum.RESERVED ? SeatAvailability.RESERVED :
                     SeatAvailability.FREE;

            return seatStatusMapper.toDto(seat, availability);
         })
         .toList();

      return new ProjectionSeatLayoutDto(
         projection.getId(),
         projection.getDateOfProjection(),
         projection.getTimeOfProjection().toLocalTime(),

         new MovieSeatDto(
            movie.getId(),
            movie.getTitle(),
            movie.getDuration(),
            movie.getPgRating(),
            movie.getCoverImageUrl()
         ),
         new VenueSeatDto(
            venue.getId(),
            venue.getName(),
            venue.getStreet(),
            venue.getLocation().getCity()
         ),

         new CinemaHallSeatDto(
            hall.getId(),
            hall.getName()
         ),

         seatDtos
      );
   }
}
