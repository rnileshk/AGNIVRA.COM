package com.agnivra.backend.project.repository;

import com.agnivra.backend.enums.ProjectStatus;
import com.agnivra.backend.project.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Optional<Project> findByProjectId(String projectId);

    boolean existsByProjectId(String projectId);

    Page<Project> findByStatus(ProjectStatus status, Pageable pageable);

    @Query("""
            SELECT p FROM Project p
            WHERE
                LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(p.projectId) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    Page<Project> searchProjects(String keyword, Pageable pageable);

    long countByStatus(ProjectStatus status);
}