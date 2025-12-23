package com.example.claim_service.services;

import java.util.Optional;
import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.claim_service.domain.dtos.ContractDTO;

@FeignClient(name = "contract-service", url = "${application.config.contract-url}")
public interface ContractService {

    @GetMapping("/client/{clientId}/contract/{contractId}")
    Optional<ContractDTO> getContract(@PathVariable("clientId") UUID clientId, @PathVariable("contractId") UUID contractId);
}
