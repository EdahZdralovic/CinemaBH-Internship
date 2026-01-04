package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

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

}