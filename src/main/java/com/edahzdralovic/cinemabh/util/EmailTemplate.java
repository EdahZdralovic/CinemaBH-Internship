package com.edahzdralovic.cinemabh.util;

import com.edahzdralovic.cinemabh.model.enums.VerificationType;

import java.util.List;

public class EmailTemplate{

   public String buildHtml(String code, VerificationType type){
      boolean isVerify = type == VerificationType.EMAIL_VERIFY;

      String title = isVerify ? "Verify your email" : "Reset your password";
      String headline = isVerify ? "Confirm your email address" : "Reset your password";
      String intro = isVerify
         ? "Thanks for signing up for CineBH. Use the code below to verify your email."
         : "We received a request to reset your CineBH password. Use the code below to continue.";

      int year = java.time.Year.now().getValue();

      return """
         <!doctype html>
         <html lang="en">
         <head>
           <meta charset="utf-8" />
           <meta name="viewport" content="width=device-width, initial-scale=1" />
           <meta name="color-scheme" content="light dark" />
           <meta name="supported-color-schemes" content="light dark" />
           <title>%s</title>
           <style>
             @media (prefers-color-scheme: dark) {
               body, .page { background: #0b1220 !important; }
               .card { background: #111827 !important; }
               .headline { color: #f9fafb !important; }
               .text { color: #d1d5db !important; }
               .muted { color: #9ca3af !important; }
               .codeBox { background: #0f172a !important; border-color: #1f2937 !important; }
               .code { color: #f9fafb !important; }
               .footer { background: #0f172a !important; border-color: #1f2937 !important; }
             }
           </style>
         </head>
         
         <body class="page" style="margin:0;padding:0;font-family:Arial,Helvetica,sans-serif;color:#111827;">
           <table role="presentation" width="100%%" cellspacing="0" cellpadding="0"
                  style="background:#f6f7fb;padding:32px 16px;">
             <tr>
               <td align="center">
         
                 <table class="card" role="presentation" width="600" cellspacing="0" cellpadding="0"
                        style="max-width:600px;background:#ffffff;border-radius:16px;overflow:hidden;
                               box-shadow:0 10px 30px rgba(17,24,39,0.08);">
         
                   <tr>
                     <td style="padding:22px 28px;background:#0b1220;
                                background:linear-gradient(135deg,#0b1220 0%%,#111827 60%%,#0b1220 100%%);">
                       <table role="presentation" width="100%%" cellspacing="0" cellpadding="0">
                         <tr>
                           <td align="left" style="vertical-align:middle;">
                             <img src="https://cinebh.vercel.app/assets/logos/Logo.png"
                                  width="120" alt="CineBH"
                                  style="display:block;outline:none;text-decoration:none;border:0;" />
                           </td>
                         </tr>
                       </table>
                     </td>
                   </tr>
         
                   <tr>
                     <td style="padding:28px;">
                       <h1 class="headline" style="margin:0 0 10px;font-size:22px;line-height:1.25;color:#111827;">
                         %s
                       </h1>
         
                       <p class="text" style="margin:0 0 18px;font-size:15px;line-height:1.6;color:#374151;">
                         %s
                       </p>
         
                       <div class="codeBox"
                            style="background:#f3f4f6;border-radius:12px;padding:16px 18px;margin:18px 0;border:1px solid #e5e7eb;">
                         <p class="muted" style="margin:0 0 8px;font-size:13px;color:#6b7280;">Your code</p>
         
                         <div class="code"
                              style="font-size:32px;letter-spacing:6px;font-weight:700;color:#111827;">
                           %s
                         </div>
         
                         <p class="muted" style="margin:10px 0 0;font-size:12px;color:#6b7280;">
                           Valid for the next <b>10 minutes</b>.
                         </p>
                       </div>
         
                       <p class="muted" style="margin:18px 0 0;font-size:12px;line-height:1.6;color:#6b7280;">
                         If you didn’t request this, you can safely ignore this email.
                       </p>
                     </td>
                   </tr>
         
                   <tr>
                     <td class="footer" style="padding:18px 28px;background:#f9fafb;border-top:1px solid #e5e7eb;">
                       <p class="muted" style="margin:0;font-size:12px;color:#6b7280;">
                         © %d CineBH • This is an automated message.
                       </p>
                     </td>
                   </tr>
         
                 </table>
         
                 <p class="muted" style="margin:14px 0 0;font-size:11px;color:#9ca3af;">
                   Sent from <span style="color:#6b7280;">noreply@mail.edahzdralovic.life</span>
                 </p>
         
               </td>
             </tr>
           </table>
         </body>
         </html>
         """.formatted(
         title,
         headline,
         intro,
         code,
         year
      );
   }

   public String buildPaymentSuccessHtml(
      String fullName,
      Long bookingId,
      String movieTitle,
      String venueName,
      String hallName,
      String projectionDate,
      String projectionTime,
      List <String> seats,
      long amountKM
   ){
      int year = java.time.Year.now().getValue();

      String seatsHtml = seats.stream()
         .map(seat -> "<span style=\"display:inline-block;background:#111827;color:#fff;"
            + "padding:4px 8px;border-radius:8px;font-size:12px;margin-left:4px;\">"
            + seat + "</span>")
         .reduce("", String::concat);

      return """
         <!doctype html>
         <html lang="en">
         <head>
           <meta charset="utf-8" />
           <title>Payment successful</title>
         </head>
         
         <body style="margin:0;font-family:Arial;background:#f6f7fb;">
           <table width="100%%" cellpadding="0" cellspacing="0">
             <tr>
               <td align="center" style="padding:32px;">
                 <table width="600" style="background:#fff;border-radius:16px;">
                   <tr>
                     <td style="padding:24px;background:#0b1220;">
                       <img src="https://cinebh.vercel.app/assets/logos/Logo.png" width="120"/>
                     </td>
                   </tr>
         
                   <tr>
                     <td style="padding:28px;">
                       <h2>Payment successful 🎉</h2>
                       <p>Hi <b>%s</b>, your ticket is confirmed.</p>
         
                       <table width="100%%" style="background:#f3f4f6;border-radius:12px;padding:16px;">
                         <tr><td>Movie</td><td align="right"><b>%s</b></td></tr>
                         <tr><td>Cinema</td><td align="right">%s</td></tr>
                         <tr><td>Hall</td><td align="right">%s</td></tr>
                         <tr><td>Date</td><td align="right">%s</td></tr>
                         <tr><td>Time</td><td align="right">%s</td></tr>
                         <tr><td>Seats</td><td align="right">%s</td></tr>
                         <tr><td>Total</td><td align="right"><b>%d KM</b></td></tr>
                         <tr><td>Booking</td><td align="right">#%d</td></tr>
                       </table>
         
                       <p style="margin-top:16px;">Enjoy the movie 🍿</p>
                     </td>
                   </tr>
         
                   <tr>
                     <td style="padding:16px;text-align:center;font-size:12px;color:#6b7280;">
                       © %d CineBH
                     </td>
                   </tr>
                 </table>
               </td>
             </tr>
           </table>
         </body>
         </html>
         """
         .formatted(fullName, movieTitle, venueName, hallName, projectionDate, projectionTime, seatsHtml, amountKM,
            bookingId, year);
   }

}


