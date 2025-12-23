package com.example.contract_service.mappers;

import com.example.contract_service.domain.dtos.ContractDTO;
import com.example.contract_service.domain.entities.Contract;

public interface ContractMapper {
    public Contract toEntity(ContractDTO contractDTO);
    public ContractDTO toResponse(Contract contract);
}
