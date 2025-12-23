package com.example.client_service.mappers;

import com.example.client_service.domain.dtos.ClientDTO;
import com.example.client_service.domain.entities.Client;

public interface ClientMapper {
    public Client toEntity(ClientDTO clientDTO);
    public ClientDTO toResponse(Client client);
}
