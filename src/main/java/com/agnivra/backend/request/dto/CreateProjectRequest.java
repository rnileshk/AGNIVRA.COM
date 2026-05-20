package com.agnivra.backend.request.dto;

public class CreateProjectRequest {

    private String clientName;
    private String email;
    private String phone;
    private String companyName;
    private String projectTitle;
    private String projectCategory;
    private String budgetRange;
    private String timeline;
    private String description;
    private String requiredFeatures;

    public CreateProjectRequest() {
    }

    public String getClientName() {
        return clientName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public String getProjectCategory() {
        return projectCategory;
    }

    public String getBudgetRange() {
        return budgetRange;
    }

    public String getTimeline() {
        return timeline;
    }

    public String getDescription() {
        return description;
    }

    public String getRequiredFeatures() {
        return requiredFeatures;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public void setProjectCategory(String projectCategory) {
        this.projectCategory = projectCategory;
    }

    public void setBudgetRange(String budgetRange) {
        this.budgetRange = budgetRange;
    }

    public void setTimeline(String timeline) {
        this.timeline = timeline;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRequiredFeatures(String requiredFeatures) {
        this.requiredFeatures = requiredFeatures;
    }
}