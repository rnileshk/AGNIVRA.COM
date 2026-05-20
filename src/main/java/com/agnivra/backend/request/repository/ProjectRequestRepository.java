package com.agnivra.backend.request.repository;

import com.agnivra.backend.enums.RequestStatus;
import com.agnivra.backend.request.entity.ProjectRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjectRequestRepository
        extends JpaRepository<ProjectRequest, Long> {

    Optional<ProjectRequest> findByRequestId(String requestId);

    boolean existsByRequestId(String requestId);

    Page<ProjectRequest> findByStatus(
            RequestStatus status,
            Pageable pageable
    );

    Page<ProjectRequest> findByDeletedFalse(Pageable pageable);

    long countByStatus(RequestStatus status);
}