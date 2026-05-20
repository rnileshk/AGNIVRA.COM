package com.agnivra.backend.project.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "project_employee_assignments")
public class ProjectEmployeeAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private List<Long> employeeId;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    public ProjectEmployeeAssignment() {
    }

    public Long getId() {
        return id;
    }

    public List<Long> getEmployeeId() {
        return employeeId;
    }

    public Project getProject() {
        return project;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId1(List<Long> employeeId) {
        this.employeeId = employeeId;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public void setEmployeeId(List<Long> employeeIds) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setEmployeeId'");
    }
}