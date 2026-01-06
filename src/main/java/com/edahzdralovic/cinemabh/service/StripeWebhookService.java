package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.exception.badrequest.BookingNotPayable;
import com.edahzdralovic.cinemabh.exception.notfound.BookingNotFound;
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
import java.util.List;

import static com.edahzdralovic.cinemabh.util.StringConstants.BOOKING_ID;
import static com.edahzdralovic.cinemabh.util.StringConstants.STRIPE_PAYMENT_INTEND_SUCCEEDED;

@Service
@RequiredArgsConstructor
public class StripeWebhookService {

   private final BookingRepository bookingRepository;
   private final EmailService emailService;

   @Value("${STRIPE_WEBHOOK_SECRET}")
   private String webhookSecret;

   public void handleWebhook(String payload, String signature) {

      Event event;

      try {
         event = Webhook.constructEvent(payload, signature, webhookSecret);
      } catch (Exception e) {

         System.err.println(" Invalid Stripe signature");
         return;
      }

      System.out.println(" Stripe event received: " + event.getType());


      if (!STRIPE_PAYMENT_INTEND_SUCCEEDED.equals(event.getType())) {
         return;
      }


      try {
         PaymentIntent intent =
            (PaymentIntent) event.getDataObjectDeserializer()
               .getObject()
               .orElseThrow(() -> new IllegalStateException("PaymentIntent missing"));

         String bookingIdRaw = intent.getMetadata().get(BOOKING_ID);
         if (bookingIdRaw == null) {
            throw new IllegalStateException("Missing bookingId in metadata");
         }

         Long bookingId = Long.valueOf(bookingIdRaw);

         Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(BookingNotFound::new);


         if (booking.getStatus() == BookingStatusEnum.PAID) {
            System.out.println(" Booking already PAID, ignoring duplicate webhook");
            return;
         }

         Ticket firstTicket = booking.getTickets().stream()
            .findFirst()
            .orElseThrow(BookingNotPayable::new);

         var projection = firstTicket.getProjection();

         String movieTitle = projection.getMovie().getTitle();
         String venueName = projection.getCinemaHall().getVenue().getName();
         String hallName = projection.getCinemaHall().getName();
         String projectionDate = projection.getDateOfProjection().toLocalDate().toString();
         String projectionTime = projection.getTimeOfProjection().toLocalTime().toString();

         List<String> seats = booking.getTickets().stream()
            .map(t -> t.getSeat().getSeatRow() + t.getSeat().getSeatColumn())
            .toList();

         long totalPriceKM = booking.getTickets().stream()
            .mapToLong(t -> t.getSeat().getSeatType().getPrice().longValue())
            .sum();

         booking.setStatus(BookingStatusEnum.PAID);
         booking.setPaidAt(new Timestamp(System.currentTimeMillis()));
         bookingRepository.save(booking);

         try {
            emailService.sendPaymentSuccessEmail(
               booking.getUser().getEmail(),
               booking.getUser().getFullName(),
               booking.getId(),
               movieTitle,
               venueName,
               hallName,
               projectionDate,
               projectionTime,
               seats,
               totalPriceKM
            );
         } catch (Exception mailEx) {
            System.err.println(" Email failed but payment is confirmed");
            mailEx.printStackTrace();
         }

      } catch (Exception e) {

         System.err.println("Error while processing Stripe webhook");
         e.printStackTrace();
      }
   }
}
