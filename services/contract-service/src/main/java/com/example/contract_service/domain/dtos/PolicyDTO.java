package com.example.contract_service.domain.dtos;

import java.math.BigDecimal;
import java.util.UUID;

import com.example.contract_service.domain.entities.PolicyStatus;
import com.example.contract_service.domain.entities.PolicyType;

public record PolicyDTO(
    UUID id,
    String name,
    String description,
    BigDecimal coverageAmount,
    BigDecimal premiumAmount,
    Integer durationInMonths,
    PolicyStatus policyStatus,
    PolicyType policyType
) {
}
