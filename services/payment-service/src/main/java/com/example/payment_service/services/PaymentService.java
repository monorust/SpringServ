package com.example.payment_service.services;

import java.util.List;
import java.util.UUID;

import com.example.payment_service.domain.dtos.PaymentDTO;

public interface PaymentService {
    public void createPayment(PaymentDTO paymentDTO);
    public PaymentDTO getPayment(UUID paymentId);
    public List<PaymentDTO> getAllPayments();
}
