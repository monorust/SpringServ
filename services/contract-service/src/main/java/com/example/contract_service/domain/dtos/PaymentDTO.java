package com.example.contract_service.domain.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentDTO(
    UUID id,
    BigDecimal premiumAmount,
    String clientFirstname,
    String clientLastname,
    String clientEmail
) {
}
