package com.example.contract_service.domain.dtos;

import java.util.Date;
import java.util.UUID;

public record ClientDTO(
    UUID id,
    String firstname,
    String lastname,
    String email,
    String phoneNumber,
    String address,
    Date dateOfBirth
) { 
}
