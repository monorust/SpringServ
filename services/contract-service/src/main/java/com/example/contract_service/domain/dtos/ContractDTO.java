package com.example.contract_service.domain.dtos;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.UUID;

import com.example.contract_service.domain.entities.PolicyType;

public record ContractDTO(
    UUID id,
    UUID clientId,
    String clientFirstname,
    String clientLastname,
    String clientEmail,
    String clientPhoneNumber,
    String clientAddress,
    Date clientDateOfBirth,
    UUID policyId,
    String policyName,
    String policyDescription,
    BigDecimal coverageAmount,
    BigDecimal premiumAmount,
    Integer durationInMonths,
    PolicyType policyType,
    ZonedDateTime createdAt
) {
}
