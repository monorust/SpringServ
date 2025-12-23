package com.example.payment_service.mappers.Impl;

import org.springframework.stereotype.Component;

import com.example.payment_service.domain.dtos.PaymentDTO;
import com.example.payment_service.domain.entities.Payment;
import com.example.payment_service.mappers.PaymentMapper;

@Component
public class PaymentMapperImpl implements PaymentMapper {

    @Override
    public Payment toEntity(PaymentDTO paymentDTO) {
        return Payment.builder()
                .id(paymentDTO.id())
                .premiumAmount(paymentDTO.premiumAmount())
                .clientFirstname(paymentDTO.clientFirstname())
                .clientLastname(paymentDTO.clientLastname())
                .clientEmail(paymentDTO.clientEmail())
                .createdAt(paymentDTO.createdAt())
                .build();
    }

    @Override
    public PaymentDTO toResponse(Payment payment) {
        return new PaymentDTO(
                payment.getId(),
                payment.getPremiumAmount(),
                payment.getClientFirstname(),
                payment.getClientLastname(),
                payment.getClientEmail(),
                payment.getCreatedAt()
        );
    }
}
