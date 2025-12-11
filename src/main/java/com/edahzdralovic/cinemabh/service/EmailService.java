package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
  private final JavaMailSender mailSender;

  public void send(
      String to,
      String code,
      VerificationType type
  ) {

    String subject = type == VerificationType.EMAIL_VERIFY
        ? "Verify your email"
        : "Reset your password";

    String message = type == VerificationType.EMAIL_VERIFY
        ? " Welcome to Cinebh. Your verification code is: " + code + ". Code is valid for next 10 minutes."
        : "Your password reset code is: " + code + ". Code is valid for next 10 minutes.";

    SimpleMailMessage mail = new SimpleMailMessage();
    mail.setFrom("Cinebh <donotreply.cinebh@gmail.com>");
    mail.setTo(to);
    mail.setSubject(subject);
    mail.setText(message);

    mailSender.send(mail);
  }
}


