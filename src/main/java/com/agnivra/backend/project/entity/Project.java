package com.agnivra.backend.project.entity;

import com.agnivra.backend.common.BaseEntity;
import com.agnivra.backend.enums.ProjectStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String projectId;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private BigDecimal budget;

    private LocalDate startDate;

    private LocalDate deadline;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status;

    @OneToMany(
            mappedBy = "project",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ProjectEmployeeAssignment> employees = new ArrayList<>();

    public Project() {
    }

    public Project(
            Long id,
            String projectId,
            String title,
            String description,
            BigDecimal budget,
            LocalDate startDate,
            LocalDate deadline,
            ProjectStatus status
    ) {
        this.id = id;
        this.projectId = projectId;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.startDate = startDate;
        this.deadline = deadline;
        this.status = status;
    }

    @PrePersist
    public void prePersist() {

        if (this.status == null) {
            this.status = ProjectStatus.PENDING;
        }
    }

    public Long getId() {
        return id;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public List<ProjectEmployeeAssignment> getEmployees() {
        return employees;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public void setEmployees(List<ProjectEmployeeAssignment> employees) {
        this.employees = employees;
    }
}