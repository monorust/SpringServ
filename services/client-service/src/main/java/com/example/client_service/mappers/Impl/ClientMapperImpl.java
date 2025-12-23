package com.example.client_service.mappers.Impl;

import org.springframework.stereotype.Component;

import com.example.client_service.domain.dtos.ClientDTO;
import com.example.client_service.domain.entities.Client;
import com.example.client_service.mappers.ClientMapper;

@Component
public class ClientMapperImpl implements ClientMapper {

    @Override
    public Client toEntity(ClientDTO clientDTO) {
        return Client.builder()
            .id(clientDTO.id())
            .firstname(clientDTO.firstname())
            .lastname(clientDTO.lastname())
            .email(clientDTO.email())
            .phoneNumber(clientDTO.phoneNumber())
            .address(clientDTO.address())
            .dateOfBirth(clientDTO.dateOfBirth())
            .build();
    }

    @Override
    public ClientDTO toResponse(Client client) {
        return new ClientDTO(
            client.getId(),
            client.getFirstname(),
            client.getLastname(),
            client.getEmail(),
            client.getPhoneNumber(),
            client.getAddress(),
            client.getDateOfBirth()
        );
    }
}
