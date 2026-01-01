package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.paymentDto.CardDto;
import com.edahzdralovic.cinemabh.dto.paymentDto.PaymentDto;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.service.PaymentService;
import com.stripe.exception.StripeException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import com.edahzdralovic.cinemabh.dto.paymentDto.BuyTicketDto;
import com.edahzdralovic.cinemabh.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

   private final PaymentService paymentService;
   private final BookingService bookingService;

   @GetMapping("/booking/{bookingId}")
   public ResponseEntity<BuyTicketDto> getBookingForPayment(
      @PathVariable Long bookingId,
      @AuthenticationPrincipal User user
   ) {
      BuyTicketDto ticket = bookingService.getBookingForPayment(bookingId, user.getId());
      return ResponseEntity.ok(ticket);
   }

   @PostMapping("/intent/{bookingId}")
   public ResponseEntity<Map<String, String>> createPaymentIntent(
      @PathVariable Long bookingId
   ) throws StripeException {
      String clientSecret = paymentService.createPaymentIntent(bookingId);
      return ResponseEntity.ok(Map.of("clientSecret", clientSecret));
   }

   @GetMapping("/cards")
   public ResponseEntity<List<CardDto>> getSavedCards(
      @AuthenticationPrincipal User user
   ) throws StripeException {
      List<CardDto> cards = paymentService.getSavedCards(user);
      return ResponseEntity.ok(cards);
   }

   @GetMapping("/page/{bookingId}")
   public ResponseEntity<PaymentDto> getPaymentPage(
      @PathVariable Long bookingId,
      @AuthenticationPrincipal User user
   ) throws StripeException {
      PaymentDto paymentPage = bookingService.getPaymentPage(bookingId, user.getId());
      return ResponseEntity.ok(paymentPage);
   }
}
