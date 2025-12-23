package com.example.claim_service.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.claim_service.domain.dtos.ClaimDTO;
import com.example.claim_service.services.ClaimService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/claim")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimService claimService;

    @PostMapping
    public ResponseEntity<UUID> createClaim(@RequestBody ClaimDTO claimDTO) {
        return ResponseEntity.ok(claimService.createClaim(claimDTO));
    }

    @GetMapping("/client/{clientId}/claim/{claimId}")
    public ResponseEntity<ClaimDTO> getClaim(@PathVariable("clientId") UUID clientId, @PathVariable("claimId") UUID claimId) {
        return ResponseEntity.ok(claimService.getClaim(clientId, claimId));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ClaimDTO>> getClaimsByClient(@PathVariable("clientId") UUID clientId) {
        return ResponseEntity.ok(claimService.getClaimsByClient(clientId));
    }

    @GetMapping
    public ResponseEntity<List<ClaimDTO>> getAllClaims() {
        return ResponseEntity.ok(claimService.getAllClaims());
    }
}
