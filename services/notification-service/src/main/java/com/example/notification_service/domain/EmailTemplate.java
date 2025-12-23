package com.example.notification_service.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum EmailTemplate {
    CONTRACT_CONFIRMATION("contract-confirmation.html", "Contract successfully created"),
    PAYMENT_CONFIRMATION("payment-confirmation.html", "Payment successfully processed"),
    CLAIM_CONFIRMATION("claim-confirmation.html", "Claim successfully filed");
    private final String template;
    private final String subject;
}
