package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.repository.BookingRepository;
import com.edahzdralovic.cinemabh.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BookingExpirationScheduler{

   private final BookingRepository bookingRepository;
   private final TicketRepository ticketRepository;

   @Scheduled(fixedRate = 60_000)
   @Transactional
   public void releaseExpiredReservations() {
      Timestamp now = Timestamp.from(Instant.now());
      List<Booking> expiredBookings = bookingRepository.findExpiredReservedBookings(now);

      if (expiredBookings.isEmpty()) {
         return;
      }

      for (Booking b : expiredBookings) {
         if (b.getStatus() != BookingStatusEnum.RESERVED) {
            continue;
         }

         ticketRepository.deleteByBookingId(b.getId());
         b.getTickets().clear();

         b.setStatus(BookingStatusEnum.EXPIRED);
         b.setReservedUntil(null);
         b.setPaymentUntil(null);

      }
   }
}