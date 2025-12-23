package com.example.payment_service.mappers;

import com.example.payment_service.domain.dtos.PaymentDTO;
import com.example.payment_service.domain.entities.Payment;

public interface PaymentMapper {
    public Payment toEntity(PaymentDTO paymentDTO);
    public PaymentDTO toResponse(Payment payment);
}
