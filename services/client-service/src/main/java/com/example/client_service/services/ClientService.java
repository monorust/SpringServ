package com.example.client_service.services;

import java.util.List;
import java.util.UUID;

import com.example.client_service.domain.dtos.ClientDTO;

public interface ClientService {
    public UUID createClient(ClientDTO clientDTO);
    public UUID updateClient(UUID clientId, ClientDTO clientDTO);
    public ClientDTO getClient(UUID clientId);
    public List<ClientDTO> getAllClients();
    public void deleteClient(UUID clientId);
}
