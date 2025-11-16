package com.restaurent.dtos;

import org.springframework.context.annotation.Bean;


public class AuthentificationRequest {

    String email;
    int password;

    public AuthentificationRequest(String email, int password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }
}
