package com.agnivra.backend.client.dto;

public class UpdateClientRequest {

    private String name;
    private String email;
    private String phone;
    private String companyName;

    public UpdateClientRequest() {
    }

    public String getName() {
        return name;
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

    public void setName(String name) {
        this.name = name;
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
}