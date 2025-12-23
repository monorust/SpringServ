package com.example.payment_service.kafka;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentConfirmation(
    UUID paymentId,
    BigDecimal premiumAmount,
    String clientFirstname,
    String clientLastname,
    String clientEmail
) {
}
