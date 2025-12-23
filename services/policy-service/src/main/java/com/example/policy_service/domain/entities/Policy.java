package com.example.policy_service.domain.entities;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "policies")
public class Policy {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "coverageAmount", nullable = false)
    private BigDecimal coverageAmount;

    @Column(name = "premiumAmount", nullable = false)
    private BigDecimal premiumAmount;

    @Column(name = "durationInMonths", nullable = false)
    private Integer durationInMonths;

    @Column(name = "policyStatus", nullable = false)
    private PolicyStatus policyStatus;

    @Column(name = "policyType", nullable = false)
    private PolicyType policyType;

    @Column(name = "createdAt", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Column(name = "updatedAt", nullable = false)
    private ZonedDateTime updatedAt;
}
