package com.agnivra.backend.client.controller;

import com.agnivra.backend.client.dto.ClientResponse;
import com.agnivra.backend.client.dto.UpdateClientRequest;
import com.agnivra.backend.client.service.ClientService;
import com.agnivra.backend.common.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<ClientResponse>> getMyProfile() {
        return ResponseEntity.ok(
                ApiResponse.success("Client profile fetched successfully", clientService.getMyProfile())
        );
    }

    @PutMapping("/me")
    public ResponseEntity<ApiResponse<ClientResponse>> updateMyProfile(
            @RequestBody UpdateClientRequest request
    ) {
        return ResponseEntity.ok(
                ApiResponse.success("Client profile updated successfully", clientService.updateMyProfile(request))
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientResponse>> getClientById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("Client fetched successfully", clientService.getClientById(id))
        );
    }
}