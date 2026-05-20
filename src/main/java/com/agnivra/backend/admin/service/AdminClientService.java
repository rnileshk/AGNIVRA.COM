package com.agnivra.backend.admin.service;

import com.agnivra.backend.client.dto.ClientResponse;
import com.agnivra.backend.client.entity.Client;
import com.agnivra.backend.client.repository.ClientRepository;
import com.agnivra.backend.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AdminClientService {

    private final ClientRepository clientRepository;

    public AdminClientService(
            ClientRepository clientRepository
    ) {
        this.clientRepository = clientRepository;
    }

    public Page<ClientResponse> getAllClients(
            Pageable pageable
    ) {

        return clientRepository
                .findAll(pageable)
                .map(this::mapToResponse);
    }

    public ClientResponse getClientById(
            Long id
    ) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Client not found with id: " + id
                        )
                );

        return mapToResponse(client);
    }

    private ClientResponse mapToResponse(
            Client client
    ) {

        return ClientResponse.builder()
                .id(client.getId())
                .name(client.getName())
                .email(client.getEmail())
                .phone(client.getPhone())
                .companyName(client.getCompanyName())
                .createdAt(client.getCreatedAt())
                .updatedAt(client.getUpdatedAt())
                .build();
    }
}