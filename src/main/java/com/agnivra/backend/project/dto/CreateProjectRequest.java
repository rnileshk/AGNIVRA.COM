package com.agnivra.backend.project.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CreateProjectRequest {

    private String title;
    private String description;
    private BigDecimal budget;
    private LocalDate startDate;
    private LocalDate deadline;

    public CreateProjectRequest() {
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
}