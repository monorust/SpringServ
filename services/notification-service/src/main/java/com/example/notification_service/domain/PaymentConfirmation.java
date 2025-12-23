package com.example.notification_service.domain;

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
