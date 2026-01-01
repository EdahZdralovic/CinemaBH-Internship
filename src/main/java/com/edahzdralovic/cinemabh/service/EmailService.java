package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import com.edahzdralovic.cinemabh.util.EmailTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

import static com.edahzdralovic.cinemabh.util.StringConstants.*;

@Service
public class EmailService{

   private final WebClient webClient;
   private final EmailTemplate emailTemplate = new EmailTemplate();


   public EmailService(@Value("${RESEND_API_KEY}") String apiKey){
      this.webClient = WebClient.builder()
         .baseUrl(RESEND_URL)
         .defaultHeader("Authorization", "Bearer " + apiKey)
         .defaultHeader("Content-Type", "application/json")
         .build();
   }

   public void send(String to, String code, VerificationType type){
      String subject = type == VerificationType.EMAIL_VERIFY
         ? EMAIL_SUBJECT_VERIFY
         : EMAIL_SUBJECT_RESET;

      String textMessage = type == VerificationType.EMAIL_VERIFY
         ? EMAIL_MESSAGE_VERIFY(code)
         : EMAIL_MESSAGE_RESET(code);

      String html = emailTemplate.buildHtml(code, type);

      Map <String, Object> body = Map.of(
         "from", EMAIL_FROM,
         "to", to,
         "subject", subject,
         "text", textMessage,
         "html", html
      );

      webClient.post()
         .uri(EMAIL_URL)
         .bodyValue(body)
         .retrieve()
         .onStatus(status -> status.isError(), response ->
            response.bodyToMono(String.class)
               .map(msg -> new RuntimeException("EMAIL ERROR: " + msg))
         )
         .bodyToMono(String.class)
         .block();
   }

   public void sendPaymentSuccessEmail(
      String to,
      String fullName,
      Long bookingId,
      String movieTitle,
      long amountKM
   ){
      String subject = "Payment successful 🎉";

      String textMessage = """
         Hi %s,
         
         Your payment was successful.
         
         Booking ID: %d
         Movie: %s
         Total paid: %d KM
         
         Thank you for using CineBH 🎬
         """
         .formatted(fullName, bookingId, movieTitle, amountKM);

      String html = """
         <h2>Payment successful 🎉</h2>
         <p>Hi <b>%s</b>,</p>
         <p>Your payment has been completed successfully.</p>
         <ul>
            <li><b>Booking ID:</b> %d</li>
            <li><b>Movie:</b> %s</li>
            <li><b>Total paid:</b> %d KM</li>
         </ul>
         <p>Enjoy the movie 🍿</p>
         <p><b>CineBH</b></p>
         """
         .formatted(fullName, bookingId, movieTitle, amountKM);

      Map <String, Object> body = Map.of(
         "from", EMAIL_FROM,
         "to", to,
         "subject", subject,
         "text", textMessage,
         "html", html
      );

      webClient.post()
         .uri(EMAIL_URL)
         .bodyValue(body)
         .retrieve()
         .onStatus(status -> status.isError(), response ->
            response.bodyToMono(String.class)
               .map(msg -> new RuntimeException("EMAIL ERROR: " + msg))
         )
         .bodyToMono(String.class)
         .block();
   }

}
