package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.paymentDto.BuyTicketDto;
import com.edahzdralovic.cinemabh.security.UserPrincipal;
import com.edahzdralovic.cinemabh.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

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

   @DeleteMapping("/{bookingId}/expire")
   public ResponseEntity <Void> expireBooking(
      @PathVariable Long bookingId,
      @AuthenticationPrincipal UserPrincipal principal
   ){
      Long userId = principal != null ? principal.getId() : null;
      bookingService.expireBooking(bookingId, userId);
      return ResponseEntity.ok().build();
   }

   @GetMapping("/{bookingId}/ticket.pdf")
   public ResponseEntity<byte[]> downloadTicketPdf(
      @PathVariable Long bookingId,
      @AuthenticationPrincipal UserPrincipal principal
   ) {
      Long userId = principal.getId();
      byte[] pdf = bookingService.getTicketPdf(bookingId, userId);

      return ResponseEntity.ok()
         .header("Content-Type", "application/pdf")
         .header("Content-Disposition", "attachment; filename=ticket-" + bookingId + ".pdf")
         .body(pdf);
   }


}

