package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.paymentDto.BuyTicketDto;
import com.edahzdralovic.cinemabh.dto.paymentDto.CardDto;
import com.edahzdralovic.cinemabh.dto.paymentDto.PaymentDto;
import com.edahzdralovic.cinemabh.exception.badrequest.BookingHasNoTickets;
import com.edahzdralovic.cinemabh.exception.badrequest.BookingNotPayable;
import com.edahzdralovic.cinemabh.exception.forbidden.DifferentUserPayment;
import com.edahzdralovic.cinemabh.exception.notfound.BookingNotFound;
import com.edahzdralovic.cinemabh.mapper.CinemaHallMapper;
import com.edahzdralovic.cinemabh.mapper.MovieMapper;
import com.edahzdralovic.cinemabh.mapper.ProjectionMapper;
import com.edahzdralovic.cinemabh.mapper.SeatStatusMapper;
import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.Projection;
import com.edahzdralovic.cinemabh.model.SeatSession;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.repository.BookingRepository;
import com.edahzdralovic.cinemabh.repository.TicketRepository;
import com.stripe.exception.StripeException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService{

   private final BookingRepository bookingRepository;
   private final SeatStatusMapper seatStatusMapper;
   private final PaymentService paymentService;
   private final MovieMapper movieMapper;
   private final ProjectionMapper projectionMapper;
   private final CinemaHallMapper cinemaHallMapper;
   private final TicketRepository ticketRepository;
   private final TicketService ticketService;


   public BuyTicketDto getBookingForPayment(Long bookingId, Long userId){
      Booking booking = bookingRepository.findById(bookingId)
         .orElseThrow(BookingNotFound::new);

      if(!booking.getUser().getId().equals(userId)){
         throw new DifferentUserPayment();
      }

      if(booking.getStatus() != BookingStatusEnum.RESERVED){
         throw new BookingNotPayable();
      }

      if(booking.getTickets() == null || booking.getTickets().isEmpty()){
         throw new BookingHasNoTickets();
      }

      Projection projection = booking.getTickets().get(0).getProjection();
      SeatSession seatSession = booking.getSeatSession();

      UUID sessionId = seatSession != null ? seatSession.getId() : null;
      Long expiresAt = seatSession != null
         ? seatSession.getExpiresAt().getTime()
         : null;

      return new BuyTicketDto(
         booking.getId(),
         sessionId,
         expiresAt,
         movieMapper.toDto(
            projection.getMovie(),
            projection.getDateOfProjection().toLocalDate()
         ),
         projectionMapper.toInfoDto(projection),
         cinemaHallMapper.toDto(projection.getCinemaHall()),
         seatStatusMapper.fromBookingSeats(booking)
      );

   }

   public PaymentDto getPaymentPage(Long bookingId, Long userId) throws StripeException{
      BuyTicketDto ticket = getBookingForPayment(bookingId, userId);

      bookingRepository.findById(bookingId)
         .orElseThrow(BookingNotFound::new);

      List <CardDto> cards = paymentService.getSavedCards(userId);
      String clientSecret = paymentService.createPaymentIntent(bookingId, userId);

      return new PaymentDto(ticket, cards, clientSecret);
   }

   @Transactional
   public void expireBooking(Long bookingId, Long userId){
      Booking booking = bookingRepository.findById(bookingId)
         .orElse(null);

      if(booking == null) return;
      if(booking.getStatus() != BookingStatusEnum.RESERVED) return;

      if(userId != null && booking.getUser() != null){
         if(!booking.getUser().getId().equals(userId)) return;
      }

      booking.getTickets().clear(); // orphanRemoval = true

      booking.setStatus(BookingStatusEnum.EXPIRED);
      booking.setReservedUntil(null);
      booking.setPaymentUntil(null);
   }

   @Transactional
   public byte[] getTicketPdf(Long bookingId, Long userId){
      Booking booking = bookingRepository.findForTicketPdf(bookingId)
         .orElseThrow(BookingNotFound::new);

      if(!booking.getUser().getId().equals(userId)){
         throw new DifferentUserPayment();
      }
      if(booking.getStatus() != BookingStatusEnum.PAID){
         throw new BookingNotPayable();
      }

      if(booking.getTickets().isEmpty()){
         throw new BookingHasNoTickets();
      }

      var projection = booking.getTickets().get(0).getProjection();
      var seats = booking.getTickets().stream()
         .map(t -> t.getSeat().getSeatRow() + "-" + t.getSeat().getSeatColumn())
         .toList();

      return ticketService.buildTicketPdf(
         booking.getUser().getFullName(),
         booking.getId(),
         projection.getMovie().getTitle(),
         projection.getCinemaHall().getVenue().getName(),
         projection.getCinemaHall().getName(),
         projection.getDateOfProjection().toLocalDate().toString(),
         projection.getTimeOfProjection().toString(),
         seats,
         booking.getPrice().longValue()
      );
   }

}
