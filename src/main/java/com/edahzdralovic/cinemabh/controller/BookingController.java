package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.paymentDto.BuyTicketDto;
import com.edahzdralovic.cinemabh.security.UserPrincipal;
import com.edahzdralovic.cinemabh.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController{

   private final BookingService bookingService;

   @GetMapping("/{bookingId}/payment")
   public BuyTicketDto getBookingForPayment(
      @PathVariable Long bookingId,
      @AuthenticationPrincipal UserPrincipal principal
   ){
      return bookingService.getBookingForPayment(
         bookingId,
         principal.getId()
      );
   }
}

