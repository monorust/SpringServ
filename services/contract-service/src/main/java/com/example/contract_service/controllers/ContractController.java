package com.example.contract_service.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.contract_service.domain.dtos.ContractDTO;
import com.example.contract_service.services.ContractService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/contract")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;
    
    @PostMapping
    public ResponseEntity<UUID> createContract(@RequestBody ContractDTO contractDTO) {
        return ResponseEntity.ok(contractService.createContract(contractDTO));
    }

    @GetMapping("/client/{clientId}/contract/{contractId}")
    public ResponseEntity<ContractDTO> getContract(@PathVariable("clientId") UUID clientId, @PathVariable("contractId") UUID contractId) {
        return ResponseEntity.ok(contractService.getContract(clientId, contractId));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ContractDTO>> getContractsByClient(@PathVariable("clientId") UUID clientId) {
        return ResponseEntity.ok(contractService.getContractsByClient(clientId));
    }

    @GetMapping
    public ResponseEntity<List<ContractDTO>> getAllContracts() {
        return ResponseEntity.ok(contractService.getAllContracts());
    }
}
