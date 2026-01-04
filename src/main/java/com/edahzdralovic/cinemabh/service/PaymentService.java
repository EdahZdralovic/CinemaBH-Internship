package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.paymentDto.CardDto;
import com.edahzdralovic.cinemabh.model.Booking;
import com.edahzdralovic.cinemabh.model.Ticket;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import com.edahzdralovic.cinemabh.repository.BookingRepository;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.stripe.exception.StripeException;
import com.stripe.model.Customer;
import com.stripe.model.PaymentIntent;
import com.stripe.model.PaymentMethod;
import com.stripe.model.PaymentMethodCollection;
import com.stripe.param.PaymentIntentCreateParams;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentService{

   private final BookingRepository bookingRepository;
   private final UserRepository userRepository;

   private static long applyAsLong(Ticket t){return t.getSeat().getSeatType().getPrice().longValue();}

   public String createPaymentIntent(Long bookingId, Long userId) throws StripeException{

      Booking booking = bookingRepository.findById(bookingId)
         .orElseThrow(() -> new IllegalStateException("Booking not found"));


      if(booking.getStatus() != BookingStatusEnum.RESERVED){
         throw new IllegalStateException("Booking not reservable");
      }
      User user = booking.getUser();
      String customerId = getOrCreateCustomer(user);


      long totalAmountKM = booking.getTickets().stream()
         .mapToLong(PaymentService::applyAsLong)
         .sum();

      long amountInFening = totalAmountKM * 100;

      PaymentIntentCreateParams params =
         PaymentIntentCreateParams.builder()
            .setCustomer(customerId)
            .setAmount(amountInFening)
            .setCurrency("bam")
            .putMetadata("bookingId", booking.getId().toString())
            .build();

      PaymentIntent intent = PaymentIntent.create(params);

      return intent.getClientSecret();
   }

   private String getOrCreateCustomer(User user) throws StripeException{

      if(user.getStripeCustomerId() != null){
         return user.getStripeCustomerId();
      }

      Customer customer = Customer.create(
         Map.of(
            "email", user.getEmail(),
            "name", user.getFullName()
         )
      );

      user.setStripeCustomerId(customer.getId());
      userRepository.save(user);

      return customer.getId();
   }

   public List<CardDto> getSavedCards(Long userId) throws StripeException {
      User user = userRepository.findById(userId)
         .orElseThrow(() -> new RuntimeException("User not found"));

      String customerId = user.getStripeCustomerId();
      if (customerId == null || customerId.isBlank()) {
         return List.of();
      }

      PaymentMethodCollection methods = PaymentMethod.list(
         Map.of("customer", customerId, "type", "card")
      );

      return methods.getData().stream()
         .map(pm -> new CardDto(
            pm.getId(),
            "**** **** **** " + pm.getCard().getLast4(),
            pm.getCard().getBrand(),
            pm.getCard().getExpMonth().intValue(),
            pm.getCard().getExpYear().intValue()
         ))
         .toList();
   }
}
