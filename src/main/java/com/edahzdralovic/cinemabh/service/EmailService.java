package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import com.edahzdralovic.cinemabh.util.EmailTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class EmailService{

   private final WebClient webClient;
   private final EmailTemplate emailTemplate = new EmailTemplate();


   public EmailService(@Value("${RESEND_API_KEY}") String apiKey){
      this.webClient = WebClient.builder()
         .baseUrl("https://api.resend.com")
         .defaultHeader("Authorization", "Bearer " + apiKey)
         .defaultHeader("Content-Type", "application/json")
         .build();
   }

   public void send(String to, String code, VerificationType type){
      String subject = type == VerificationType.EMAIL_VERIFY
         ? "Verify your email"
         : "Reset your password";

      String textMessage = type == VerificationType.EMAIL_VERIFY
         ? "Welcome to CineBH. Your verification code is: " + code + ". Code is valid for next 10 minutes."
         : "Your password reset code is: " + code + ". Code is valid for next 10 minutes.";

      String html = emailTemplate.buildHtml(code, type);

      Map <String, Object> body = Map.of(
         "from", "CineBH <noreply@mail.edahzdralovic.life>",
         "to", to,
         "subject", subject,
         "text", textMessage,
         "html", html
      );

      webClient.post()
         .uri("/emails")
         .bodyValue(body)
         .retrieve()
         .onStatus(status -> status.isError(), response ->
            response.bodyToMono(String.class)
               .map(msg -> new RuntimeException("EMAIL ERROR: " + msg))
         )
         .bodyToMono(String.class)
         .doOnNext(res -> System.out.println("EMAIL SENT RESPONSE: " + res))
         .block();
   }



}
