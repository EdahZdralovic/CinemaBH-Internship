package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.projectionDto.MovieSeatDto;
import com.edahzdralovic.cinemabh.dto.projectionDto.ProjectionSeatLayoutDto;
import com.edahzdralovic.cinemabh.dto.projectionDto.SeatStatusDto;
import com.edahzdralovic.cinemabh.dto.venuesDto.CinemaHallSeatDto;
import com.edahzdralovic.cinemabh.dto.venuesDto.VenueSeatDto;
import com.edahzdralovic.cinemabh.exception.notfound.ProjectionNotFoundException;
import com.edahzdralovic.cinemabh.model.*;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ProjectionSeatService{

   private final ProjectionRepository projectionRepository;
   private final SeatRepository seatRepository;
   private final TicketRepository ticketRepository;
   private final UserRepository userRepository;
   private final BookingRepository bookingRepository;

   private final SeatService seatService;

   public ProjectionSeatLayoutDto getSeatLayoutForProjection(Long projectionId){

      Projection projection = projectionRepository.findById(projectionId)
         .orElseThrow(ProjectionNotFoundException::new);

      Movie movie = projection.getMovie();
      CinemaHall hall = projection.getCinemaHall();
      Venue venue = hall.getVenue();

      List <SeatStatusDto> seatDtos = seatService.getSeatStatuses(projectionId);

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

   @Transactional
   public Long reserveSeats(Long projectionId, List <Long> seatIds, Long userId){

      Projection projection = projectionRepository.findById(projectionId)
         .orElseThrow(ProjectionNotFoundException::new);

      List <Ticket> existingTickets =
         ticketRepository.findByProjectionIdAndSeatIdIn(projectionId, seatIds);

      if(!existingTickets.isEmpty()){
         throw new IllegalStateException("Some seats are already reserved or sold");
      }

      User user = userRepository.findById(userId)
         .orElseThrow(() -> new IllegalStateException("User not found"));

      Booking booking = new Booking();
      booking.setStatus(BookingStatusEnum.RESERVED);
      booking.setUser(user);
      booking.setCreatedAt(new Timestamp(System.currentTimeMillis()));

      LocalDateTime projectionDateTime =
         LocalDateTime.of(
            projection.getDateOfProjection().toLocalDate(),
            projection.getTimeOfProjection().toLocalTime()
         );

      booking.setReservedUntil(
         Timestamp.valueOf(projectionDateTime.minusMinutes(60))
      );

      bookingRepository.saveAndFlush(booking);

      List <Seat> seats = seatRepository.findAllById(seatIds);

      List <Ticket> tickets = seats.stream().map(seat -> {
         Ticket t = new Ticket();
         t.setSeat(seat);
         t.setProjection(projection);
         t.setBooking(booking);
         t.setCreatedAt(new Timestamp(System.currentTimeMillis()));
         return t;
      }).toList();

      ticketRepository.saveAllAndFlush(tickets);

      return booking.getId();
   }
}
