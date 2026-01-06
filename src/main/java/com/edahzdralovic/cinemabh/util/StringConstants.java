package com.edahzdralovic.cinemabh.util;


import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public final class StringConstants{

   //ERRORS
   public static final String ERROR_INTERNAL = "Internal Server Error";
   public static final String USER_ALREADY_EXISTS = "User with this email already exists.";
   public static final String EMAIL_NOT_VERIFIED = "Your email is not verified, please verify your email";
   public static final String USER_NOT_FOUND = "User with this email does not exist";
   public static final String INVALID_CREDENTIALS = "Wrong email or password, please try again";
   public static final String UNEXPECTED_ERROR = "Unexpected error";
   public static final String INVALID_REFRESH_TOKEN = "Invalid refresh token";
   public static final String SESSION_EXPIRED = "Session expired";
   public static final String CODE_NOT_FOUND = "Code not found";
   public static final String INVALID_CODE = "Invalid code, please check your email";
   public static final String MAILER_FAILED = "Mail service is not available";
   public static final String EMAIL_NOT_VALID = "Your email format is not valid. ";
   public static final String PASSWORD_NOT_VALID = "Password needs to contain at least eight characters, one number " +
      "and one uppercase letter.";
   public static final String MOVIE_NOT_FOUND = "This movie is not added yet, please try another movie.";
   public static final String PROJECTION_NOT_FOUND = "This projection does not exist.";
   public static final String INTERNAL_SERVER_ERROR = "Internal Server Error";
   public static final String BOOKING_NOT_FOUND = "Booking not found. Please try again.";
   public static final String BOOKING_HAS_NO_TICKETS = "Booking has no seats. Please select at least one seat. ";
   public static final String NOT_SAME_USER_PAYMENT = "Your profile is not allowed here because this is not your " +
      "booking. ";
   public static final String BOOKING_NOT_PAYABLE = "Booking not payable. Please try with new booking.";
   public static final String SEATS_ALREADY_RESERVED = "Some seats are already reserved or sold";
   public static final String SESSION_USER_MISMATCH = "This session doesn't belong to this user.";
   public static final String TICKET_GENERATOR_FAILED = "Failed to generate ticket PDF";

   //REGEX
   public static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
   public static final String PASSWORD_REGEX = "^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9]).{8,}$";

   //KEYWORDS
   public static final String REFRESH_TOKEN_KEY_WORD = "refresh_token";
   public static final String ACCESS_TOKEN_KEY_WORD = "access_token";
   public static final String EMAIL_KEY_WORD = "email";
   public static final String ROLE_KEY_WORD = "role";
   public static final String STRIPE_PAYMENT_INTEND_SUCCEEDED = "payment_intent.succeeded";
   public static final String BOOKING_ID = "bookingId"
;

   //ROUTES
   public static final String AUTH_URL = "/api/auth";
   public static final String EMAIL_URL = "/emails";
   public static final String RESEND_URL = "https://api.resend.com";


   //SINGLE WORDS
   public static final String TIMESTAMP = "timestamp";
   public static final String ERROR = "error";
   public static final String MESSAGE = "message";
   public static final String AUTHORIZATION = "Authorization";
   public static final String BEARER = "Bearer ";
   public static final String ACCESS = "access";
   public static final String REFRESH = "refresh";
   public static final String TYPE = "type";
   public static final String NULL = "null";
   public static final String AUTH = "auth";

   //AUTHENTIFICATION KEYWORDS
   public static final String COSTUMER = "COSTUMER";

   //EMAIL STRINGS
   public static final String EMAIL_FROM = "CineBH <noreply@mail.edahzdralovic.life>";
   public static final String EMAIL_SUBJECT_VERIFY = "Verify your email";
   public static final String EMAIL_SUBJECT_RESET = "Reset your password";
   public static final String WEB_PAGE_URL = "https://cinebh.vercel.app";
   public static String EMAIL_MESSAGE_VERIFY(String code){return "Welcome to CineBH. Your verification code is: " + code + ". Code is valid for next 10 minutes.";}

   public static String EMAIL_MESSAGE_RESET(String code){
      return "Your password reset code is: " + code + ". Code is " +
         "valid for next 10 minutes.";
   }
}
