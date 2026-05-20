package com.agnivra.backend.client.service;

import com.agnivra.backend.client.dto.ClientResponse;
import com.agnivra.backend.client.dto.UpdateClientRequest;
import com.agnivra.backend.client.entity.Client;
import com.agnivra.backend.client.repository.ClientRepository;
import com.agnivra.backend.exception.DuplicateResourceException;
import com.agnivra.backend.exception.ResourceNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client createOrGetClient(String name, String email, String phone, String companyName) {
        String cleanedEmail = cleanEmail(email);

        if (cleanedEmail == null || cleanedEmail.isBlank()) {
            throw new IllegalArgumentException("Client email is required");
        }

        return clientRepository.findByEmail(cleanedEmail)
                .map(existingClient -> updateMissingClientInfo(existingClient, name, phone, companyName))
                .orElseGet(() -> createClient(name, cleanedEmail, phone, companyName));
    }

    @Transactional(readOnly = true)
    public List<ClientResponse> getAllClients() {
        return clientRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"))
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Page<ClientResponse> getAllClients(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));

        if (keyword == null || keyword.isBlank()) {
            return clientRepository.findAll(pageable).map(this::mapToResponse);
        }

        String search = keyword.trim();

        return clientRepository
                .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContainingIgnoreCaseOrCompanyNameContainingIgnoreCase(
                        search, search, search, search, pageable
                )
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public ClientResponse getClientById(Long id) {
        return mapToResponse(findClientEntityById(id));
    }

    @Transactional(readOnly = true)
    public ClientResponse getClientByEmail(String email) {
        Client client = clientRepository.findByEmail(cleanEmail(email))
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with email: " + email));

        return mapToResponse(client);
    }

    public ClientResponse updateClient(Long id, UpdateClientRequest request) {
        Client client = findClientEntityById(id);
        updateClientFields(client, request);
        return mapToResponse(clientRepository.save(client));
    }

    public void deleteClient(Long id) {
        Client client = findClientEntityById(id);
        clientRepository.delete(client);
    }

    @Transactional(readOnly = true)
    public Client findClientEntityById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public ClientResponse getMyProfile() {
        String email = getLoggedInEmail();

        Client client = clientRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Client profile not found with email: " + email));

        return mapToResponse(client);
    }

    public ClientResponse updateMyProfile(UpdateClientRequest request) {
        String email = getLoggedInEmail();

        Client client = clientRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Client profile not found with email: " + email));

        updateClientFields(client, request);

        return mapToResponse(clientRepository.save(client));
    }

    private Client createClient(String name, String email, String phone, String companyName) {
        Client client = new Client();
        client.setName(clean(name));
        client.setEmail(cleanEmail(email));
        client.setPhone(clean(phone));
        client.setCompanyName(clean(companyName));

        return clientRepository.save(client);
    }

    private Client updateMissingClientInfo(Client client, String name, String phone, String companyName) {
        boolean updated = false;

        if ((client.getName() == null || client.getName().isBlank()) && name != null && !name.isBlank()) {
            client.setName(name.trim());
            updated = true;
        }

        if ((client.getPhone() == null || client.getPhone().isBlank()) && phone != null && !phone.isBlank()) {
            client.setPhone(phone.trim());
            updated = true;
        }

        if ((client.getCompanyName() == null || client.getCompanyName().isBlank())
                && companyName != null && !companyName.isBlank()) {
            client.setCompanyName(companyName.trim());
            updated = true;
        }

        return updated ? clientRepository.save(client) : client;
    }

    private void updateClientFields(Client client, UpdateClientRequest request) {
        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            String newEmail = cleanEmail(request.getEmail());

            if (!newEmail.equalsIgnoreCase(client.getEmail())
                    && clientRepository.existsByEmail(newEmail)) {
                throw new DuplicateResourceException("Client already exists with email: " + newEmail);
            }

            client.setEmail(newEmail);
        }

        if (request.getName() != null && !request.getName().isBlank()) {
            client.setName(request.getName().trim());
        }

        if (request.getPhone() != null && !request.getPhone().isBlank()) {
            client.setPhone(request.getPhone().trim());
        }

        if (request.getCompanyName() != null) {
            client.setCompanyName(request.getCompanyName().trim());
        }
    }

    private ClientResponse mapToResponse(Client client) {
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

    private String clean(String value) {
        return value == null ? null : value.trim();
    }

    private String cleanEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }

    private String getLoggedInEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null) {
            throw new ResourceNotFoundException("Logged-in client not found");
        }

        return authentication.getName();
    }
}