package com.example.payment_service.domain.entities;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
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
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "premiumAmount", nullable = false)
    private BigDecimal premiumAmount;

    @Column(name = "clientFirstname", nullable = false)
    private String clientFirstname;

    @Column(name = "clientLastname", nullable = false)
    private String clientLastname;

    @Column(name = "clientEmail", nullable = false)
    private String clientEmail;

    @Column(name = "createdAt", nullable = false)
    private ZonedDateTime createdAt;
}
