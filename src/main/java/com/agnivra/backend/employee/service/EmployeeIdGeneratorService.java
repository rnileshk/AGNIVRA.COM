package com.agnivra.backend.employee.service;

import com.agnivra.backend.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.Year;

@Service
public class EmployeeIdGeneratorService {

    private final EmployeeRepository employeeRepository;

    public EmployeeIdGeneratorService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public String generateEmployeeId() {

        long nextNumber = employeeRepository.count() + 1;

        return String.format(
                "AGN-EMP-%d-%04d",
                Year.now().getValue(),
                nextNumber
        );
    }
}