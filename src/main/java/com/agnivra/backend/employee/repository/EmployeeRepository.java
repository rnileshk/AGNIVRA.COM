package com.agnivra.backend.employee.repository;

import com.agnivra.backend.employee.entity.Employee;
import com.agnivra.backend.enums.EmployeeStatus;
import com.agnivra.backend.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmployeeId(String employeeId);

    Optional<Employee> findByEmail(String email);

    boolean existsByEmployeeId(String employeeId);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    Page<Employee> findByStatus(EmployeeStatus status, Pageable pageable);

    Page<Employee> findByRole(Role role, Pageable pageable);

    Page<Employee> findByDepartmentIgnoreCase(String department, Pageable pageable);

    Page<Employee> findByStatusAndRole(
            EmployeeStatus status,
            Role role,
            Pageable pageable
    );

    Page<Employee> findByStatusAndDepartmentIgnoreCase(
            EmployeeStatus status,
            String department,
            Pageable pageable
    );

    @Query("""
            SELECT e FROM Employee e
            WHERE
                LOWER(e.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(e.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(e.employeeId) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(e.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(e.department) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(e.designation) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    Page<Employee> searchEmployees(
            @Param("keyword") String keyword,
            Pageable pageable
    );

    long countByStatus(EmployeeStatus status);

    long countByRole(Role role);

    long countByDepartmentIgnoreCase(String department);
}