package com.example.contract_service.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.contract_service.domain.entities.Contract;

@Repository
public interface ContractRepository extends JpaRepository<Contract, UUID> {
    Optional<Contract> findByClientIdAndId(UUID clientId, UUID contractId);
    List<Contract> findByClientId(UUID clientId);
}
