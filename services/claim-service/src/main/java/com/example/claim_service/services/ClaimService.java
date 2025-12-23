package com.example.claim_service.services;

import java.util.List;
import java.util.UUID;

import com.example.claim_service.domain.dtos.ClaimDTO;

public interface ClaimService {
    public UUID createClaim(ClaimDTO claimDTO);
    public ClaimDTO getClaim(UUID clientId, UUID claimId);
    public List<ClaimDTO> getClaimsByClient(UUID clientId);
    public List<ClaimDTO> getAllClaims();
}
