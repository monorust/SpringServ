package com.example.client_service.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.client_service.domain.entities.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, UUID> {
}
