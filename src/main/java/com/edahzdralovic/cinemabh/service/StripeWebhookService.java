package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.Ticket;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.repository.BookingRepository;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
@RequiredArgsConstructor
public class StripeWebhookService{

   private final BookingRepository bookingRepository;
   private final EmailService emailService;

   @Value("${stripe.webhook-secret:}")
   private String webhookSecret;

   public void handleWebhook(String payload, String signature) throws Exception{

      Event event = Webhook.constructEvent(
         payload,
         signature,
         webhookSecret
      );

      if("payment_intent.succeeded".equals(event.getType())){

         PaymentIntent intent =
            (PaymentIntent) event.getDataObjectDeserializer()
               .getObject()
               .orElseThrow();

         Long bookingId =
            Long.valueOf(intent.getMetadata().get("bookingId"));

         Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new IllegalStateException("Booking not found"));

         Ticket firstTicket = booking.getTickets().stream()
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("No tickets in booking"));

         String movieTitle =
            firstTicket.getProjection().getMovie().getTitle();

         long totalPriceKM = booking.getTickets().stream()
            .mapToLong(t -> t.getSeat().getSeatType().getPrice().longValue())
            .sum();

         booking.setStatus(BookingStatusEnum.PAID);
         booking.setPaidAt(new Timestamp(System.currentTimeMillis()));
         bookingRepository.save(booking);

         emailService.sendPaymentSuccessEmail(
            booking.getUser().getEmail(),
            booking.getUser().getFullName(),
            booking.getId(),
            movieTitle,
            totalPriceKM
         );
      }
   }
}
