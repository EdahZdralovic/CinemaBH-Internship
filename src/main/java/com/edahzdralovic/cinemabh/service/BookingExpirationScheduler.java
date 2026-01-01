package com.edahzdralovic.cinemabh.service;


import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BookingExpirationScheduler {

   private final BookingRepository bookingRepository;

   @Scheduled(fixedRate = 60_000)
   public void releaseExpiredReservations() {

      Timestamp now = Timestamp.from(Instant.now());

      List <Booking> expiredBookings =
         bookingRepository.findByStatusAndReservedUntilBefore(
            BookingStatusEnum.RESERVED,
            now
         );

      for (Booking booking : expiredBookings) {
         booking.setStatus(BookingStatusEnum.EXPIRED);
         booking.setReservedUntil(null);
      }

      bookingRepository.saveAll(expiredBookings);
   }
}
