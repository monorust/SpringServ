package com.example.notification_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.notification_service.domain.ClaimConfirmation;
import com.example.notification_service.domain.ContractConfirmation;
import com.example.notification_service.domain.PaymentConfirmation;
import com.example.notification_service.services.EmailService;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = "contract-topic")
    public void consumeContractConfirmation(ContractConfirmation contractConfirmation) throws MessagingException {
        log.info("Received contract confirmation: {}", contractConfirmation);
        emailService.sendContractEmail(contractConfirmation);
    }

    @KafkaListener(topics = "payment-topic")
    public void consumePaymentConfirmation(PaymentConfirmation paymentConfirmation) throws MessagingException {
        log.info("Received payment confirmation: {}", paymentConfirmation);
        emailService.sendPaymentEmail(paymentConfirmation);
    }

    @KafkaListener(topics = "claim-topic")
    public void consumeClaimConfirmation(ClaimConfirmation claimConfirmation) throws MessagingException {
        log.info("Received claim confirmation: {}", claimConfirmation);
        emailService.sendClaimEmail(claimConfirmation);
    }
}
