package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository <Booking, Long>{

   List <Booking> findByStatusAndReservedUntilBefore(BookingStatusEnum status, Timestamp time);

   List <Booking> findByStatusAndPaymentUntilBefore(BookingStatusEnum status, Timestamp time);


   List <Booking> findByUserId(Long userId);

   @Query("""
         SELECT b FROM Booking b
         WHERE b.status = 'RESERVED'
         AND (
              (b.paymentUntil IS NOT NULL AND b.paymentUntil < :now)
              OR
              (b.reservedUntil IS NOT NULL AND b.reservedUntil < :now)
         )
      """)
   List <Booking> findExpiredReservedBookings(@Param("now") Timestamp now);

   @Query("""
         select b from Booking b
         join fetch b.user
         join fetch b.tickets t
         join fetch t.seat
         join fetch t.projection p
         join fetch p.movie
         join fetch p.cinemaHall h
         join fetch h.venue
         where b.id = :bookingId
      """)
   Optional <Booking> findForTicketPdf(@Param("bookingId") Long bookingId);

}