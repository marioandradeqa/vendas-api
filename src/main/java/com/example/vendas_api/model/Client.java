package com.example.vendas_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.UUID; // Import UUID

@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // Change type to UUID
    private String telefone;
    private String cpfCnpj;
    private String nome;
    private String email;

    public Client() {
    }

    public Client(UUID id, String telefone, String cpfCnpj, String nome, String email) { // Change constructor parameter type
        this.id = id;
        this.telefone = telefone;
        this.cpfCnpj = cpfCnpj;
        this.nome = nome;
        this.email = email;
    }

    public UUID getId() { // Change return type
        return id;
    }

    public void setId(UUID id) { // Change parameter type
        this.id = id;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

