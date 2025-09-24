package com.practice.prtc_store.models;

import jakarta.validation.constraints.NotEmpty;

public class ClientDto {
    @NotEmpty(message = "Name field is required")
    private String name;

    @NotEmpty(message = "Telephone field is required")
    private String telephone;

    @NotEmpty(message = "Email field is required")
    private String email;

    @NotEmpty(message = "Address field is required")
    private String address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
