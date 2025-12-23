package com.example.client_service.services.Impl;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.client_service.domain.dtos.ClientDTO;
import com.example.client_service.domain.entities.Client;
import com.example.client_service.mappers.ClientMapper;
import com.example.client_service.repositories.ClientRepository;
import com.example.client_service.services.ClientService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public UUID createClient(ClientDTO clientDTO) {
        if (clientDTO.id() != null) {
            throw new IllegalArgumentException("Client ID should not be provided");
        }
        if (clientDTO.firstname() == null || clientDTO.firstname().isBlank()) {
            throw new IllegalArgumentException("Client firstname is required");
        }
        if (clientDTO.lastname() == null || clientDTO.lastname().isBlank()) {
            throw new IllegalArgumentException("Client lastname is required");
        }
        if (clientDTO.email() == null || clientDTO.email().isBlank()) {
            throw new IllegalArgumentException("Client email is required");
        }
        if (clientDTO.phoneNumber() == null || clientDTO.phoneNumber().isBlank()) {
            throw new IllegalArgumentException("Client phone number is required");
        }
        if (clientDTO.address() == null || clientDTO.address().isBlank()) {
            throw new IllegalArgumentException("Client address is required");
        }
        if (clientDTO.dateOfBirth() == null) {
            throw new IllegalArgumentException("Client date of birth is required");
        }
        Client client = clientMapper.toEntity(clientDTO);
        client.setCreatedAt(ZonedDateTime.now());
        client.setUpdatedAt(ZonedDateTime.now());
        return clientRepository.save(client).getId();
    }

    @Override
    public UUID updateClient(UUID clientId, ClientDTO clientDTO) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        if (clientDTO.firstname() != null && !clientDTO.firstname().isBlank()) {
            client.setFirstname(clientDTO.firstname());
        }
        if (clientDTO.lastname() != null && !clientDTO.lastname().isBlank()) {
            client.setLastname(clientDTO.lastname());
        }
        if (clientDTO.email() != null && !clientDTO.email().isBlank()) {
            client.setEmail(clientDTO.email());
        }
        if (clientDTO.phoneNumber() != null && !clientDTO.phoneNumber().isBlank()) {
            client.setPhoneNumber(clientDTO.phoneNumber());
        }
        if (clientDTO.address() != null && !clientDTO.address().isBlank()) {
            client.setAddress(clientDTO.address());
        }
        if (clientDTO.dateOfBirth() != null) {
            client.setDateOfBirth(clientDTO.dateOfBirth());
        }
        client.setUpdatedAt(ZonedDateTime.now());
        return clientRepository.save(client).getId();
    }

    @Override
    public ClientDTO getClient(UUID clientId) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        return clientRepository.findById(clientId)
                .map(clientMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));
    }

    @Override
    public List<ClientDTO> getAllClients() {
        return clientRepository.findAll()
                .stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteClient(UUID clientId) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));
        clientRepository.delete(client);
    }
}
