package com.agnivra.backend.request.service;

import com.agnivra.backend.request.repository.ProjectRequestRepository;
import org.springframework.stereotype.Service;

import java.time.Year;

@Service
public class RequestIdGeneratorService {

    private final ProjectRequestRepository projectRequestRepository;

    public RequestIdGeneratorService(ProjectRequestRepository projectRequestRepository) {
        this.projectRequestRepository = projectRequestRepository;
    }

    public String generateRequestId() {
        long nextNumber = projectRequestRepository.count() + 1;

        return String.format(
                "REQ-%d-%04d",
                Year.now().getValue(),
                nextNumber
        );
    }
}