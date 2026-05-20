package com.agnivra.backend.employee.entity;

import com.agnivra.backend.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "employee_project_assignments",
        indexes = {
                @Index(name = "idx_assignment_employee", columnList = "employee_id"),
                @Index(name = "idx_assignment_project", columnList = "project_id")
        },
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_employee_project_assignment",
                        columnNames = {"employee_id", "project_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeProjectAssignment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     Project entity baad me create hoga.
     Isliye yaha projectId Long rakha gaya hai,
     taki circular dependency aur compile issue na aaye.
    */
    @Column(name = "project_id", nullable = false)
    private Long projectId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "assigned_role", length = 100)
    private String assignedRole;

    @Column(name = "assigned_date")
    private LocalDate assignedDate;

    @Column(name = "is_active", nullable = false)
    private boolean active;

    @PrePersist
    public void prePersist() {
        if (assignedDate == null) {
            assignedDate = LocalDate.now();
        }

        active = true;
    }
}