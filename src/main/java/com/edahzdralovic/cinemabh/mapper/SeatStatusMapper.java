package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.SeatStatusDto;
import com.edahzdralovic.cinemabh.model.Seat;
import com.edahzdralovic.cinemabh.model.enums.SeatAvailability;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SeatStatusMapper {

   @Mapping(target = "row", source = "seat.seatRow")
   @Mapping(target = "column", source = "seat.seatColumn")
   @Mapping(target = "type", source = "seat.seatType.type")
   @Mapping(target = "availability", source = "availability")
   SeatStatusDto toDto(Seat seat, SeatAvailability availability);
}
