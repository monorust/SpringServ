package com.example.policy_service.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.policy_service.domain.dtos.PolicyDTO;
import com.example.policy_service.domain.entities.PolicyType;
import com.example.policy_service.services.PolicyService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/v1/policy")
@RequiredArgsConstructor
public class PolicyController {

    private final PolicyService policyService;

    @PostMapping
    public ResponseEntity<UUID> createPolicy(@RequestBody PolicyDTO policyDTO) {
        return ResponseEntity.ok(policyService.createPolicy(policyDTO));
    }

    @PutMapping("/{policyId}")
    public ResponseEntity<UUID> updatePolicy(@PathVariable("policyId") UUID policyId, @RequestBody PolicyDTO policyDTO) {
        return ResponseEntity.ok(policyService.updatePolicy(policyId, policyDTO));
    }

    @GetMapping("/{policyId}")
    public ResponseEntity<PolicyDTO> getPolicy(@PathVariable("policyId") UUID policyId) {
        return ResponseEntity.ok(policyService.getPolicy(policyId));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<PolicyDTO>> getPoliciesByPolicyType(@PathVariable("type") PolicyType policyType) {
        return ResponseEntity.ok(policyService.getPoliciesByPolicyType(policyType));
    }

    @GetMapping
    public ResponseEntity<List<PolicyDTO>> getAllPolicies() {
        return ResponseEntity.ok(policyService.getAllPolicies());
    }

    @DeleteMapping("/{policyId}")
    public void deletePolicy(@PathVariable("policyId") UUID policyId) {
        policyService.deletePolicy(policyId);
    }
}
