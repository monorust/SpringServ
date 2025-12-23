package com.example.contract_service.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.contract_service.domain.dtos.PaymentDTO;

@FeignClient(name = "payment-service", url = "${application.config.payment-url}")
public interface PaymentService {

    @PostMapping
    void createPayment(PaymentDTO paymentDTO);
}
