package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.paymentDto.BuyTicketDto;
import com.edahzdralovic.cinemabh.model.Booking;
import org.mapstruct.Mapper;

@Mapper(
   componentModel = "spring",
   uses = {
      MovieMapper.class,
      ProjectionMapper.class,
      CinemaHallMapper.class
   }
)
public interface BookingPaymentMapper{


}
