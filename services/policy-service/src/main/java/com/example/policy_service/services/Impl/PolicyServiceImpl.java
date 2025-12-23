package com.example.policy_service.services.Impl;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.policy_service.domain.dtos.PolicyDTO;
import com.example.policy_service.domain.entities.PolicyType;
import com.example.policy_service.domain.entities.Policy;
import com.example.policy_service.mappers.PolicyMapper;
import com.example.policy_service.repositories.PolicyRepository;
import com.example.policy_service.services.PolicyService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PolicyServiceImpl implements PolicyService {

    private final PolicyRepository policyRepository;
    private final PolicyMapper policyMapper;
    
    @Override
    public UUID createPolicy(PolicyDTO policyDTO) {
        if (policyDTO.id() != null) {
            throw new IllegalArgumentException("Policy ID should not be provided");
        }
        if (policyDTO.name() == null || policyDTO.name().isBlank()) {
            throw new IllegalArgumentException("Policy name is required");
        }
        if (policyDTO.description() == null || policyDTO.description().isBlank()) {
            throw new IllegalArgumentException("Policy description is required");
        }
        if (policyDTO.coverageAmount() == null || policyDTO.coverageAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Coverage Amount should be positive");
        }
        if (policyDTO.premiumAmount() == null || policyDTO.premiumAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Premium Amount should be positive");
        }
        if (policyDTO.durationInMonths() == null) {
            throw new IllegalArgumentException("Duration is required");
        }
        if (policyDTO.policyStatus() == null) {
            throw new IllegalArgumentException("Policy Status is required");
        }
        if (policyDTO.policyType() == null) {
            throw new IllegalArgumentException("Policy Type is required");
        }
        Policy policy = policyMapper.toEntity(policyDTO);
        policy.setCreatedAt(ZonedDateTime.now());
        policy.setUpdatedAt(ZonedDateTime.now());
        return policyRepository.save(policy).getId();
    }

    @Override
    public UUID updatePolicy(UUID policyId, PolicyDTO policyDTO) {
        if (policyId == null) {
            throw new IllegalArgumentException("Policy ID is required");
        }
        Policy policy = policyRepository.findById(policyId).orElseThrow(() -> new IllegalArgumentException("Policy not found"));
        
        if (policyDTO.name() != null && !policyDTO.name().isBlank()) {
            policy.setName(policyDTO.name());
        }
        if (policyDTO.description() != null && !policyDTO.description().isBlank()) {
            policy.setDescription(policyDTO.description());
        }
        if (policyDTO.coverageAmount() != null && policyDTO.coverageAmount().compareTo(BigDecimal.ZERO) > 0) {
            policy.setCoverageAmount(policyDTO.coverageAmount());
        }
        if (policyDTO.premiumAmount() != null && policyDTO.premiumAmount().compareTo(BigDecimal.ZERO) > 0) {
            policy.setPremiumAmount(policyDTO.premiumAmount());
        }
        if (policyDTO.durationInMonths() != null) {
            policy.setDurationInMonths(policyDTO.durationInMonths());
        }
        if (policyDTO.policyStatus() != null) {
            policy.setPolicyStatus(policyDTO.policyStatus());
        }
        if (policyDTO.policyType() != null) {
            policy.setPolicyType(policyDTO.policyType());
        }
        policy.setUpdatedAt(ZonedDateTime.now());
        return policyRepository.save(policy).getId();
    }

    @Override
    public PolicyDTO getPolicy(UUID policyId) {
        if (policyId == null) {
            throw new IllegalArgumentException("Policy ID is required");
        }
        return policyRepository.findById(policyId)
            .map(policyMapper::toResponse)
            .orElseThrow(() -> new IllegalArgumentException("Policy not found"));
    }

    @Override
    public List<PolicyDTO> getPoliciesByPolicyType(PolicyType policyType) {
        if (policyType == null) {
            throw new IllegalArgumentException("Policy type is required");
        }
        return policyRepository.findByPolicyType(policyType)
            .stream()
            .map(policyMapper::toResponse)
            .toList();
    }

    @Override
    public List<PolicyDTO> getAllPolicies() {
        return policyRepository.findAll()
            .stream()
            .map(policyMapper::toResponse)
            .toList();
    }

    @Override
    public void deletePolicy(UUID policyId) {
        if (policyId == null) {
            throw new IllegalArgumentException("Policy ID is required");
        }
        Policy policy = policyRepository.findById(policyId).orElseThrow(() -> new IllegalArgumentException("Policy not found"));
        policyRepository.delete(policy);
    }
}
