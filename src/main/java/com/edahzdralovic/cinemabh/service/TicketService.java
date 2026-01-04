package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.util.EmailTemplate;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

import static com.edahzdralovic.cinemabh.util.StringConstants.TICKET_GENERATOR_FAILED;
import static com.edahzdralovic.cinemabh.util.StringConstants.WEB_PAGE_URL;

@Service
public class TicketService {

   private final EmailTemplate emailTemplate = new EmailTemplate();

   public byte[] buildTicketPdf(
      String fullName,
      Long bookingId,
      String movieTitle,
      String venueName,
      String hallName,
      String projectionDate,
      String projectionTime,
      java.util.List<String> seats,
      long amountKM
   ) {
      String html = emailTemplate.buildPaymentSuccessHtml(
         fullName, bookingId, movieTitle, venueName, hallName,
         projectionDate, projectionTime, seats, amountKM
      );

      try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
         PdfRendererBuilder builder = new PdfRendererBuilder();

         builder.withHtmlContent(html, WEB_PAGE_URL);

         builder.toStream(out);
         builder.run();
         return out.toByteArray();
      } catch (Exception e) {
         throw new RuntimeException(TICKET_GENERATOR_FAILED, e);
      }
   }
}