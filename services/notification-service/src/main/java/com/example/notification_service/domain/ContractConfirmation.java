package com.example.notification_service.domain;

import java.math.BigDecimal;
import java.util.UUID;

public record ContractConfirmation(
    UUID contractId,
    String clientFirstname,
    String clientLastname,
    String clientEmail,
    String policyName,
    BigDecimal coverageAmount,
    BigDecimal premiumAmount,
    Integer durationInMonths
) {
}
