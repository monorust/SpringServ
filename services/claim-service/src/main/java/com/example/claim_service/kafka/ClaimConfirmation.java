package com.example.claim_service.kafka;

import java.math.BigDecimal;
import java.util.UUID;

public record ClaimConfirmation(
    UUID claimId,
    UUID contractId,
    String clientFirstname,
    String clientLastname,
    String clientEmail,
    String policyName,
    BigDecimal coverageAmount
) {
}
