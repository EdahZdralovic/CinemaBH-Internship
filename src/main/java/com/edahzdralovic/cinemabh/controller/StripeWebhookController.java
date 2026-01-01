package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.service.StripeWebhookService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class StripeWebhookController {
   private final StripeWebhookService webhookService;

   @PostMapping("/webhook")
   public ResponseEntity <Void> handleStripeWebhook(
      HttpServletRequest request
   ) throws Exception {

      String payload =
         request.getReader().lines().collect(Collectors.joining());

      String signature =
         request.getHeader("Stripe-Signature");
      webhookService.handleWebhook(payload, signature);
      return ResponseEntity.ok().build();
   }
}
