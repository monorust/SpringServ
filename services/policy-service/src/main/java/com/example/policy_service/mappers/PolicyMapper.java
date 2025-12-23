package com.example.policy_service.mappers;

import com.example.policy_service.domain.dtos.PolicyDTO;
import com.example.policy_service.domain.entities.Policy;

public interface PolicyMapper {
    public Policy toEntity(PolicyDTO policyDTO);
    public PolicyDTO toResponse(Policy policy);
}
