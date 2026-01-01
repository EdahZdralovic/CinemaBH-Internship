package com.edahzdralovic.cinemabh.dto.paymentDto;

public record CardDto(
   String id,
   String maskedNumber,
   String brand,
   Integer expMonth,
   Integer expYear
) {}
