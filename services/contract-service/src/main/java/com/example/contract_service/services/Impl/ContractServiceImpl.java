package com.example.contract_service.services.Impl;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.contract_service.domain.dtos.ContractDTO;
import com.example.contract_service.domain.dtos.PaymentDTO;
import com.example.contract_service.domain.dtos.ClientDTO;
import com.example.contract_service.domain.dtos.PolicyDTO;
import com.example.contract_service.domain.entities.Contract;
import com.example.contract_service.domain.entities.PolicyStatus;
import com.example.contract_service.kafka.ContractConfirmation;
import com.example.contract_service.kafka.ContractProducer;
import com.example.contract_service.mappers.ContractMapper;
import com.example.contract_service.repositories.ContractRepository;
import com.example.contract_service.services.ContractService;
import com.example.contract_service.services.PaymentService;
import com.example.contract_service.services.ClientService;
import com.example.contract_service.services.PolicyService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final ContractMapper contractMapper;
    private final ContractProducer contractProducer;
    private final ClientService clientService;
    private final PolicyService policyService;
    private final PaymentService paymentService;
    
    @Override
    public UUID createContract(ContractDTO contractDTO) {
        if (contractDTO.clientId() == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        if (contractDTO.policyId() == null) {
            throw new IllegalArgumentException("Policy ID is required");
        }
        ClientDTO clientDTO = clientService.getClient(contractDTO.clientId()).orElseThrow(() -> new IllegalArgumentException("Client not found"));
        PolicyDTO policyDTO = policyService.getPolicy(contractDTO.policyId()).orElseThrow(() -> new IllegalArgumentException("Policy not found"));
        if (policyDTO.policyStatus() == PolicyStatus.DISCONTINUED) {
            throw new IllegalArgumentException("Policy is no longer available");
        }
        Contract contract = contractMapper.toEntity(contractDTO);
        contract.setClientId(clientDTO.id());
        contract.setClientFirstname(clientDTO.firstname());
        contract.setClientLastname(clientDTO.lastname());
        contract.setClientEmail(clientDTO.email());
        contract.setClientPhoneNumber(clientDTO.phoneNumber());
        contract.setClientAddress(clientDTO.address());
        contract.setClientDateOfBirth(clientDTO.dateOfBirth());
        contract.setPolicyId(policyDTO.id());
        contract.setPolicyName(policyDTO.name());
        contract.setPolicyDescription(policyDTO.description());
        contract.setCoverageAmount(policyDTO.coverageAmount());
        contract.setPremiumAmount(policyDTO.premiumAmount());
        contract.setDurationInMonths(policyDTO.durationInMonths());
        contract.setPolicyType(policyDTO.policyType());
        paymentService.createPayment(
            new PaymentDTO(
                null,
                contract.getPremiumAmount(),
                contract.getClientFirstname(),
                contract.getClientLastname(),
                contract.getClientEmail()
            )
        );
        contract.setCreatedAt(ZonedDateTime.now());
        UUID contractId = contractRepository.save(contract).getId();
        contractProducer.sendContractConfirmation(
            new ContractConfirmation(
                contractId,
                contract.getClientFirstname(),
                contract.getClientLastname(),
                contract.getClientEmail(),
                contract.getPolicyName(),
                contract.getCoverageAmount(),
                contract.getPremiumAmount(),
                contract.getDurationInMonths()
            )
        );
        return contractId;
    }

    @Override
    public ContractDTO getContract(UUID clientId, UUID contractId) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        if (contractId == null) {
            throw new IllegalArgumentException("Contract ID is required");
        }
        return contractRepository.findByClientIdAndId(clientId, contractId)
                .map(contractMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Contract not found"));
    }

    @Override
    public List<ContractDTO> getContractsByClient(UUID clientId) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        return contractRepository.findByClientId(clientId)
                .stream()
                .map(contractMapper::toResponse)
                .toList();
    }

    @Override
    public List<ContractDTO> getAllContracts() {
        return contractRepository.findAll()
                .stream()
                .map(contractMapper::toResponse)
                .toList();
    }
}
