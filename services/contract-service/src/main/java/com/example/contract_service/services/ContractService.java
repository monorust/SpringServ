package com.example.contract_service.services;

import java.util.List;
import java.util.UUID;

import com.example.contract_service.domain.dtos.ContractDTO;

public interface ContractService {
    public UUID createContract(ContractDTO contractDTO);
    public ContractDTO getContract(UUID clientId, UUID contractId);
    public List<ContractDTO> getContractsByClient(UUID clientId);
    public List<ContractDTO> getAllContracts();
}
