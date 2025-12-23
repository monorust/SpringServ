package com.example.claim_service.mappers.Impl;

import org.springframework.stereotype.Component;

import com.example.claim_service.domain.dtos.ClaimDTO;
import com.example.claim_service.domain.entities.Claim;
import com.example.claim_service.mappers.ClaimMapper;

@Component
public class ClaimMapperImpl implements ClaimMapper {

    @Override
    public Claim toEntity(ClaimDTO claimDTO) {
        return Claim.builder()
                .id(claimDTO.id())
                .contractId(claimDTO.contractId())
                .clientId(claimDTO.clientId())
                .clientFirstname(claimDTO.clientFirstname())
                .clientLastname(claimDTO.clientLastname())
                .clientEmail(claimDTO.clientEmail())
                .clientPhoneNumber(claimDTO.clientPhoneNumber())
                .clientAddress(claimDTO.clientAddress())
                .clientDateOfBirth(claimDTO.clientDateOfBirth())
                .policyId(claimDTO.policyId())
                .policyName(claimDTO.policyName())
                .policyDescription(claimDTO.policyDescription())
                .coverageAmount(claimDTO.coverageAmount())
                .premiumAmount(claimDTO.premiumAmount())
                .durationInMonths(claimDTO.durationInMonths())
                .policyType(claimDTO.policyType())
                .createdAt(claimDTO.createdAt())
                .updatedAt(claimDTO.updatedAt())
                .build();
    }

    @Override
    public ClaimDTO toResponse(Claim claim) {
        return new ClaimDTO(
                claim.getId(),
                claim.getContractId(),
                claim.getClientId(),
                claim.getClientFirstname(),
                claim.getClientLastname(),
                claim.getClientEmail(),
                claim.getClientPhoneNumber(),
                claim.getClientAddress(),
                claim.getClientDateOfBirth(),
                claim.getPolicyId(),
                claim.getPolicyName(),
                claim.getPolicyDescription(),
                claim.getCoverageAmount(),
                claim.getPremiumAmount(),
                claim.getDurationInMonths(),
                claim.getPolicyType(),
                claim.getCreatedAt(),
                claim.getUpdatedAt()
        );
    }
}
