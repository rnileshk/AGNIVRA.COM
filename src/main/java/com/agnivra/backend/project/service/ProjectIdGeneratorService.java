package com.agnivra.backend.project.service;

import com.agnivra.backend.project.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.time.Year;

@Service
public class ProjectIdGeneratorService {

    private final ProjectRepository projectRepository;

    public ProjectIdGeneratorService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public String generateProjectId() {

        long nextNumber = projectRepository.count() + 1;

        return String.format(
                "AGN-PRJ-%d-%04d",
                Year.now().getValue(),
                nextNumber
        );
    }
}