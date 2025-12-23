package com.example.policy_service.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.policy_service.domain.entities.Policy;
import com.example.policy_service.domain.entities.PolicyType;

import java.util.List;
import java.util.UUID;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, UUID> {
    List<Policy> findByPolicyType(PolicyType policyType);
}
