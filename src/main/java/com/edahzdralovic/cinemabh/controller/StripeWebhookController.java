package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.service.StripeWebhookService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class StripeWebhookController {
   private final StripeWebhookService webhookService;

   @PostMapping("/webhook")
   public ResponseEntity<Void> handleStripeWebhook(
      @RequestBody String payload,
      @RequestHeader("Stripe-Signature") String signature
   ) throws Exception {

      webhookService.handleWebhook(payload, signature);
      return ResponseEntity.ok().build();
   }

}
