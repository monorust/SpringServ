package com.example.claim_service.mappers;

import com.example.claim_service.domain.dtos.ClaimDTO;
import com.example.claim_service.domain.entities.Claim;

public interface ClaimMapper {
    public Claim toEntity(ClaimDTO claimDTO);
    public ClaimDTO toResponse(Claim claim);
}
