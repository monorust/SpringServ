package com.example.policy_service.services;

import java.util.List;
import java.util.UUID;

import com.example.policy_service.domain.dtos.PolicyDTO;
import com.example.policy_service.domain.entities.PolicyType;

public interface PolicyService {
    public UUID createPolicy(PolicyDTO policyDTO);
    public UUID updatePolicy(UUID policyId, PolicyDTO policyDTO);
    public PolicyDTO getPolicy(UUID policyId);
    public List<PolicyDTO> getPoliciesByPolicyType(PolicyType policyType);
    public List<PolicyDTO> getAllPolicies();
    public void deletePolicy(UUID policyId);
}
