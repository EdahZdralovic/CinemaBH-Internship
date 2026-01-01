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


   default BuyTicketDto toBaseDto(Booking booking){
      if(booking == null || booking.getTickets() == null || booking.getTickets().isEmpty()){
         return null;
      }
      var projection = booking.getTickets().get(0).getProjection();
      return new BuyTicketDto(

         null,
         null, // projection - map from projection
         null, // hall - map from projection.getCinemaHall()
         null  // seats - will be set separately
      );
   }
}
