package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.paymentDto.BuyTicketDto;
import com.edahzdralovic.cinemabh.dto.paymentDto.CardDto;
import com.edahzdralovic.cinemabh.dto.paymentDto.PaymentDto;
import com.edahzdralovic.cinemabh.mapper.MovieMapper;
import com.edahzdralovic.cinemabh.mapper.ProjectionMapper;
import com.edahzdralovic.cinemabh.mapper.CinemaHallMapper;
import com.edahzdralovic.cinemabh.mapper.SeatStatusMapper;
import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.Projection;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.repository.BookingRepository;
import com.stripe.exception.StripeException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

   private final BookingRepository bookingRepository;
   private final SeatStatusMapper seatStatusMapper;
   private final PaymentService paymentService;
   private final MovieMapper movieMapper;
   private final ProjectionMapper projectionMapper;
   private final CinemaHallMapper cinemaHallMapper;

   public BuyTicketDto getBookingForPayment(Long bookingId, Long userId) {
      Booking booking = bookingRepository.findById(bookingId)
         .orElseThrow(() -> new IllegalStateException("Booking not found"));

      if (!booking.getUser().getId().equals(userId)) {
         throw new SecurityException("Forbidden");
      } //maybe this if can be deleted

      if (booking.getStatus() != BookingStatusEnum.RESERVED) {
         throw new IllegalStateException("Booking not payable");
      }

      if (booking.getTickets() == null || booking.getTickets().isEmpty()) {
         throw new IllegalStateException("Booking has no tickets");
      }

      Projection projection = booking.getTickets().get(0).getProjection();

      return new BuyTicketDto(
         movieMapper.toDto(projection.getMovie(), projection.getDateOfProjection().toLocalDate()),
         projectionMapper.toInfoDto(projection),
         cinemaHallMapper.toDto(projection.getCinemaHall()),
         seatStatusMapper.fromBookingSeats(booking)
      );
   }

   public PaymentDto getPaymentPage(Long bookingId, Long userId) throws StripeException {
      BuyTicketDto ticket = getBookingForPayment(bookingId, userId);

      Booking booking = bookingRepository.findById(bookingId)
         .orElseThrow(() -> new IllegalStateException("Booking not found"));

      List<CardDto> cards = paymentService.getSavedCards(booking.getUser());
      String clientSecret = paymentService.createPaymentIntent(bookingId);

      return new PaymentDto(ticket, cards, clientSecret);
   }
}