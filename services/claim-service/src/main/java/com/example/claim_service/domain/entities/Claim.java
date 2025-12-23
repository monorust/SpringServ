package com.example.claim_service.domain.entities;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.UUID;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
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
@EntityListeners(AuditingEntityListener.class)
@Table(name = "claims")
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "contractId", nullable = false)
    private UUID contractId;

    @Column(name = "clientId", nullable = false)
    private UUID clientId;

    @Column(name = "clientFirstname", nullable = false)
    private String clientFirstname;

    @Column(name = "clientLastname", nullable = false)
    private String clientLastname;

    @Column(name = "clientEmail", nullable = false)
    private String clientEmail;

    @Column(name = "clientPhoneNumber", nullable = false)
    private String clientPhoneNumber;

    @Column(name = "clientAddress", nullable = false)
    private String clientAddress;

    @Column(name = "clientDateOfBirth", nullable = false)
    private Date clientDateOfBirth;

    @Column(name = "policyId", nullable = false)
    private UUID policyId;

    @Column(name = "policyName", nullable = false)
    private String policyName;

    @Column(name = "policyDescription", nullable = false)
    private String policyDescription;

    @Column(name = "coverageAmount", nullable = false)
    private BigDecimal coverageAmount;

    @Column(name = "premiumAmount", nullable = false)
    private BigDecimal premiumAmount;

    @Column(name = "durationInMonths", nullable = false)
    private Integer durationInMonths;

    @Column(name = "policyType", nullable = false)
    private PolicyType policyType;

    @Column(name = "createdAt", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Column(name = "updatedAt", nullable = false)
    private ZonedDateTime updatedAt;
}