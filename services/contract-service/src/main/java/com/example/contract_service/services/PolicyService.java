package com.example.contract_service.services;

import java.util.Optional;
import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.contract_service.domain.dtos.PolicyDTO;

@FeignClient(name = "policy-service", url = "${application.config.policy-url}")
public interface PolicyService {

    @GetMapping("/{policyId}")
    Optional<PolicyDTO> getPolicy(@PathVariable("policyId") UUID policyId);
}
