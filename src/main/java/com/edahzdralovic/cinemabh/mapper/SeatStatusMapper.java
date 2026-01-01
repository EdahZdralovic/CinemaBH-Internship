package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.projectionDto.SeatStatusDto;
import com.edahzdralovic.cinemabh.model.Seat;
import com.edahzdralovic.cinemabh.model.enums.SeatAvailability;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.edahzdralovic.cinemabh.model.Booking;
import java.util.List;

@Mapper(componentModel = "spring")
public interface SeatStatusMapper {

   @Mapping(target = "id", source = "seat.id")
   @Mapping(target = "row", source = "seat.seatRow")
   @Mapping(target = "column", source = "seat.seatColumn")
   @Mapping(target = "type", source = "seat.seatType.type")
   @Mapping(target = "availability", source = "availability")
   SeatStatusDto toDto(Seat seat, SeatAvailability availability);

   default List<SeatStatusDto> fromBookingSeats(Booking booking) {
      return booking.getTickets().stream()
         .map(ticket -> toDto(
            ticket.getSeat(),
            booking.getStatus() == com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum.PAID
               ? SeatAvailability.SOLD
               : SeatAvailability.RESERVED
         ))
         .toList();
   }
}
