package com.example.contract_service.services;

import java.util.Optional;
import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.contract_service.domain.dtos.ClientDTO;

@FeignClient(name = "client-service", url = "${application.config.client-url}")
public interface ClientService {

    @GetMapping("/{clientId}")
    Optional<ClientDTO> getClient(@PathVariable("clientId") UUID clientId);
}
