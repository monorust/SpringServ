package com.example.payment_service.services.Impl;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.payment_service.domain.dtos.PaymentDTO;
import com.example.payment_service.domain.entities.Payment;
import com.example.payment_service.kafka.PaymentConfirmation;
import com.example.payment_service.kafka.PaymentProducer;
import com.example.payment_service.mappers.PaymentMapper;
import com.example.payment_service.repositories.PaymentRepository;
import com.example.payment_service.services.PaymentService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final PaymentProducer paymentProducer;
    
    @Override
    public void createPayment(PaymentDTO paymentDTO) {
        if (paymentDTO.id() != null) {
            throw new IllegalArgumentException("Payment ID should not be provided");
        }
        if (paymentDTO.premiumAmount() == null || paymentDTO.premiumAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Premium Amount should be positive");
        }
        if (paymentDTO.clientFirstname() == null || paymentDTO.clientFirstname().isBlank()) {
            throw new IllegalArgumentException("Client Firstname is required");
        }
        if (paymentDTO.clientLastname() == null || paymentDTO.clientLastname().isBlank()) {
            throw new IllegalArgumentException("Client Lastname is required");
        }
        if (paymentDTO.clientEmail() == null || paymentDTO.clientEmail().isBlank()) {
            throw new IllegalArgumentException("Client Email is required");
        }
        Payment payment = paymentMapper.toEntity(paymentDTO);
        payment.setCreatedAt(ZonedDateTime.now());
        UUID paymentId = paymentRepository.save(payment).getId();
        paymentProducer.sendPaymentConfirmation(
            new PaymentConfirmation(
                paymentId,
                payment.getPremiumAmount(),
                payment.getClientFirstname(),
                payment.getClientLastname(),
                payment.getClientEmail()
            )
        );
    }

    @Override
    public PaymentDTO getPayment(UUID paymentId) {
        if (paymentId == null) {
            throw new IllegalArgumentException("Payment ID is required");
        }
        return paymentRepository.findById(paymentId)
            .map(paymentMapper::toResponse)
            .orElseThrow(() -> new IllegalArgumentException("Payment not found"));
    }

    @Override
    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll()
            .stream()
            .map(paymentMapper::toResponse)
            .toList();
    }
}
