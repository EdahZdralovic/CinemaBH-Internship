package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.moviesDto.MovieSeatDto;
import com.edahzdralovic.cinemabh.dto.projectionDto.ProjectionSeatLayoutDto;
import com.edahzdralovic.cinemabh.dto.projectionDto.SeatStatusDto;
import com.edahzdralovic.cinemabh.dto.venuesDto.CinemaHallSeatDto;
import com.edahzdralovic.cinemabh.dto.venuesDto.VenueSeatDto;
import com.edahzdralovic.cinemabh.exception.badrequest.SeatAlreadyReserved;
import com.edahzdralovic.cinemabh.exception.notfound.ProjectionNotFoundException;
import com.edahzdralovic.cinemabh.exception.notfound.UserNotFoundException;
import com.edahzdralovic.cinemabh.model.*;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.model.enums.ReservationModeEnum;
import com.edahzdralovic.cinemabh.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class ProjectionSeatService{

   private final ProjectionRepository projectionRepository;
   private final SeatRepository seatRepository;
   private final TicketRepository ticketRepository;
   private final UserRepository userRepository;
   private final BookingRepository bookingRepository;
   private final SeatSessionService seatSessionService;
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
   public Long reserveSeats(
      Long projectionId,
      List<Long> seatIds,
      Long userId,
      ReservationModeEnum mode,
      UUID sessionId
   ) {
      Projection projection = projectionRepository.findById(projectionId)
         .orElseThrow(ProjectionNotFoundException::new);

      SeatSession seatSession = null;

      if (mode == ReservationModeEnum.PAYMENT) {
         if (sessionId == null) {
            throw new IllegalStateException("Missing sessionId");
         }
         seatSession = seatSessionService.requireValid(sessionId, userId, projectionId);
      }

      List<Ticket> existing =
         ticketRepository.findByProjectionIdAndSeatIdIn(projectionId, seatIds);

      if (!existing.isEmpty()) throw new SeatAlreadyReserved();

      User user = userRepository.findById(userId)
         .orElseThrow(UserNotFoundException::new);

      Booking booking = new Booking();
      booking.setStatus(BookingStatusEnum.RESERVED);
      booking.setUser(user);
      booking.setCreatedAt(new Timestamp(System.currentTimeMillis()));

      if (mode == ReservationModeEnum.HOLD) {
         LocalDateTime projectionDateTime = LocalDateTime.of(
            projection.getDateOfProjection().toLocalDate(),
            projection.getTimeOfProjection().toLocalTime()
         );
         booking.setReservedUntil(Timestamp.valueOf(projectionDateTime.minusMinutes(60)));
         booking.setPaymentUntil(null);
         booking.setSeatSession(null);
      } else {
         booking.setPaymentUntil(seatSession.getExpiresAt());
         booking.setReservedUntil(null);

         booking.setSeatSession(seatSession);
      }

      bookingRepository.saveAndFlush(booking);

      List<Seat> seats = seatRepository.findAllById(seatIds);

      List<Ticket> tickets = seats.stream().map(seat -> {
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
