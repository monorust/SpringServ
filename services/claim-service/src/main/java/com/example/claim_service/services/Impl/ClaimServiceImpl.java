package com.example.claim_service.services.Impl;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.claim_service.domain.dtos.ClaimDTO;
import com.example.claim_service.domain.dtos.ContractDTO;
import com.example.claim_service.domain.entities.Claim;
import com.example.claim_service.kafka.ClaimConfirmation;
import com.example.claim_service.kafka.ClaimProducer;
import com.example.claim_service.mappers.ClaimMapper;
import com.example.claim_service.repositories.ClaimRepository;
import com.example.claim_service.services.ClaimService;
import com.example.claim_service.services.ContractService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ClaimServiceImpl implements ClaimService {

    private final ClaimRepository claimRepository;
    private final ClaimMapper claimMapper;
    private final ClaimProducer claimProducer;
    private final ContractService contractService;

    @Override
    public UUID createClaim(ClaimDTO claimDTO) {
        if (claimDTO.contractId() == null) {
            throw new IllegalArgumentException("Contract ID is required");
        }
        if (claimDTO.clientId() == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        ContractDTO contractDTO = contractService.getContract(claimDTO.clientId(), claimDTO.contractId()).orElseThrow(() -> new IllegalArgumentException("Contract not found"));
        if (ZonedDateTime.now().isAfter(contractDTO.createdAt().plusMonths(contractDTO.durationInMonths()))) {
            throw new IllegalStateException("Contract has expired.");
        }
        Claim claim = claimMapper.toEntity(claimDTO);
        claim.setClientFirstname(contractDTO.clientFirstname());
        claim.setClientLastname(contractDTO.clientLastname());
        claim.setClientEmail(contractDTO.clientEmail());
        claim.setClientPhoneNumber(contractDTO.clientPhoneNumber());
        claim.setClientAddress(contractDTO.clientAddress());
        claim.setClientDateOfBirth(contractDTO.clientDateOfBirth());
        claim.setPolicyId(contractDTO.policyId());
        claim.setPolicyName(contractDTO.policyName());
        claim.setPolicyDescription(contractDTO.policyDescription());
        claim.setCoverageAmount(contractDTO.coverageAmount());
        claim.setPremiumAmount(contractDTO.premiumAmount());
        claim.setDurationInMonths(contractDTO.durationInMonths());
        claim.setPolicyType(contractDTO.policyType());
        claim.setCreatedAt(ZonedDateTime.now());
        claim.setUpdatedAt(ZonedDateTime.now());
        UUID claimId = claimRepository.save(claim).getId();
        claimProducer.sendClaimConfirmation(
            new ClaimConfirmation(
                claimId,
                claim.getContractId(),
                claim.getClientFirstname(),
                claim.getClientLastname(),
                claim.getClientEmail(),
                claim.getPolicyName(),
                claim.getCoverageAmount()
            )
        );
        return claimId;
    }

    @Override
    public ClaimDTO getClaim(UUID clientId, UUID claimId) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        if (claimId == null) {
            throw new IllegalArgumentException("Claim ID is required");
        }
        return claimRepository.findByClientIdAndId(clientId, claimId)
                .map(claimMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Claim not found"));
    }

    @Override
    public List<ClaimDTO> getClaimsByClient(UUID clientId) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        return claimRepository.findByClientId(clientId)
                .stream()
                .map(claimMapper::toResponse)
                .toList();
    }

    @Override
    public List<ClaimDTO> getAllClaims() {
        return claimRepository.findAll()
                .stream()
                .map(claimMapper::toResponse)
                .toList();
    }
}
