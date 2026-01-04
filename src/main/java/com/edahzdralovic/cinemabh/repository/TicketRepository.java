package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository <Ticket, Long>{

   List <Ticket> findByProjectionId(Long projectionId);

   List<Ticket> findByProjectionIdAndSeatIdIn(Long projectionId, List<Long> seatIds);

   @Modifying
   @Query("DELETE FROM Ticket t WHERE t.booking.id = :bookingId")
   long deleteByBookingId(@Param("bookingId") Long bookingId);

}
