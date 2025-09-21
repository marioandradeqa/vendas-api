package com.example.vendas_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.UUID; // Import UUID

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // Change type to UUID
    private String email;
    private String password;

    public User() {
    }

    public User(UUID id, String email, String password) { // Change constructor parameter type
        this.id = id;
        this.email = email;
        this.password = password;
    }

    public UUID getId() { // Change return type
        return id;
    }

    public void setId(UUID id) { // Change parameter type
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

