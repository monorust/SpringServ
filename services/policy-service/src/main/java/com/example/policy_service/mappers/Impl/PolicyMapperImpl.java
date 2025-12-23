package com.example.policy_service.mappers.Impl;

import org.springframework.stereotype.Component;

import com.example.policy_service.domain.dtos.PolicyDTO;
import com.example.policy_service.domain.entities.Policy;
import com.example.policy_service.mappers.PolicyMapper;

@Component
public class PolicyMapperImpl implements PolicyMapper {

    @Override
    public Policy toEntity(PolicyDTO policyDTO) {
        return Policy.builder()
            .id(policyDTO.id())
            .name(policyDTO.name())
            .description(policyDTO.description())
            .coverageAmount(policyDTO.coverageAmount())
            .premiumAmount(policyDTO.premiumAmount())
            .durationInMonths(policyDTO.durationInMonths())
            .policyStatus(policyDTO.policyStatus())
            .policyType(policyDTO.policyType())
            .build();
    }

    @Override
    public PolicyDTO toResponse(Policy policy) {
        return new PolicyDTO(
            policy.getId(),
            policy.getName(),
            policy.getDescription(),
            policy.getCoverageAmount(),
            policy.getPremiumAmount(),
            policy.getDurationInMonths(),
            policy.getPolicyStatus(),
            policy.getPolicyType()
        );
    }
}
