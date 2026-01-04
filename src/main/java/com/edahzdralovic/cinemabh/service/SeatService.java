package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.projectionDto.SeatStatusDto;
import com.edahzdralovic.cinemabh.exception.notfound.ProjectionNotFoundException;
import com.edahzdralovic.cinemabh.mapper.SeatStatusMapper;
import com.edahzdralovic.cinemabh.model.Projection;
import com.edahzdralovic.cinemabh.model.Seat;
import com.edahzdralovic.cinemabh.model.Ticket;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.model.enums.SeatAvailability;
import com.edahzdralovic.cinemabh.repository.ProjectionRepository;
import com.edahzdralovic.cinemabh.repository.SeatRepository;
import com.edahzdralovic.cinemabh.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatService {

   private final ProjectionRepository projectionRepository;
   private final SeatRepository seatRepository;
   private final TicketRepository ticketRepository;
   private final SeatStatusMapper seatStatusMapper;

   public List<SeatStatusDto> getSeatStatuses(Long projectionId) {

      Projection projection = projectionRepository.findById(projectionId)
         .orElseThrow(ProjectionNotFoundException::new);

      Long hallId = projection.getCinemaHall().getId();

      List<Seat> seats = seatRepository.findByHallId(hallId);

      Map<Long, BookingStatusEnum> seatStatusMap =
         ticketRepository.findByProjectionId(projectionId)
            .stream()
            .collect(Collectors.toMap(
               t -> t.getSeat().getId(),
               t -> t.getBooking().getStatus(),
               (a, b) -> a
            ));

      return seats.stream()
         .map(seat -> {
            BookingStatusEnum status = seatStatusMap.get(seat.getId());
            SeatAvailability availability = mapToAvailability(status);
            return seatStatusMapper.toDto(seat, availability);
         })
         .toList();
   }

   private SeatAvailability mapToAvailability(BookingStatusEnum status) {
      if (status == null) return SeatAvailability.FREE;
      if (status == BookingStatusEnum.PAID) return SeatAvailability.SOLD;
      if (status == BookingStatusEnum.RESERVED) return SeatAvailability.RESERVED;
      return SeatAvailability.FREE;
   }
}
