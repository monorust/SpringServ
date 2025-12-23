package com.example.contract_service.mappers.Impl;

import org.springframework.stereotype.Component;

import com.example.contract_service.domain.dtos.ContractDTO;
import com.example.contract_service.domain.entities.Contract;
import com.example.contract_service.mappers.ContractMapper;

@Component
public class ContractMapperImpl implements ContractMapper {

    @Override
    public Contract toEntity(ContractDTO contractDTO) {
        return Contract.builder()
                .id(contractDTO.id())
                .clientId(contractDTO.clientId())
                .clientFirstname(contractDTO.clientFirstname())
                .clientLastname(contractDTO.clientLastname())
                .clientEmail(contractDTO.clientEmail())
                .clientPhoneNumber(contractDTO.clientPhoneNumber())
                .clientAddress(contractDTO.clientAddress())
                .clientDateOfBirth(contractDTO.clientDateOfBirth())
                .policyId(contractDTO.policyId())
                .policyName(contractDTO.policyName())
                .policyDescription(contractDTO.policyDescription())
                .coverageAmount(contractDTO.coverageAmount())
                .premiumAmount(contractDTO.premiumAmount())
                .durationInMonths(contractDTO.durationInMonths())
                .policyType(contractDTO.policyType())
                .createdAt(contractDTO.createdAt())
                .build();
    }

    @Override
    public ContractDTO toResponse(Contract contract) {
        return new ContractDTO(
                contract.getId(),
                contract.getClientId(),
                contract.getClientFirstname(),
                contract.getClientLastname(),
                contract.getClientEmail(),
                contract.getClientPhoneNumber(),
                contract.getClientAddress(),
                contract.getClientDateOfBirth(),
                contract.getPolicyId(),
                contract.getPolicyName(),
                contract.getPolicyDescription(),
                contract.getCoverageAmount(),
                contract.getPremiumAmount(),
                contract.getDurationInMonths(),
                contract.getPolicyType(),
                contract.getCreatedAt()
        );
    }
}
