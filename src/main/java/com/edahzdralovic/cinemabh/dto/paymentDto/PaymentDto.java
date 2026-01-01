package com.edahzdralovic.cinemabh.dto.paymentDto;

import java.util.List;

public record PaymentDto(
   BuyTicketDto ticket,
   List<CardDto> savedCards,
   String clientSecret
) {}
