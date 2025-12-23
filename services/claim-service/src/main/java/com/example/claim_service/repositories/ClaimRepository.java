package com.example.claim_service.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.claim_service.domain.entities.Claim;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, UUID> {
    Optional<Claim> findByClientIdAndId(UUID clientId, UUID claimId);
    List<Claim> findByClientId(UUID clientId);
}
