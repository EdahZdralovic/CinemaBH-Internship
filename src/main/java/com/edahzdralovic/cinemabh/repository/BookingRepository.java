package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository <Booking, Long>{

   List <Booking> findByStatusAndReservedUntilBefore(
      BookingStatusEnum status,
      Timestamp time
   );

   List<Booking> findByUserId(Long userId);
}