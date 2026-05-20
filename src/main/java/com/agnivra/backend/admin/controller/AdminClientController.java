package com.agnivra.backend.admin.controller;

import com.agnivra.backend.client.dto.ClientResponse;
import com.agnivra.backend.client.dto.UpdateClientRequest;
import com.agnivra.backend.client.service.ClientService;
import com.agnivra.backend.common.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/clients")
@PreAuthorize("hasRole('ADMIN')")
public class AdminClientController {

    private final ClientService clientService;

    public AdminClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ClientResponse>>> getAllClients(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Clients fetched successfully",
                        clientService.getAllClients(keyword, page, size)
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientResponse>> getClientById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Client fetched successfully",
                        clientService.getClientById(id)
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientResponse>> updateClient(
            @PathVariable Long id,
            @RequestBody UpdateClientRequest request
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Client updated successfully",
                        clientService.updateClient(id, request)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteClient(
            @PathVariable Long id
    ) {
        clientService.deleteClient(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Client deleted successfully",
                        null
                )
        );
    }
}