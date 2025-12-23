package com.example.payment_service.domain.dtos;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public record PaymentDTO(
    UUID id,
    BigDecimal premiumAmount,
    String clientFirstname,
    String clientLastname,
    String clientEmail,
    ZonedDateTime createdAt
) {
}
