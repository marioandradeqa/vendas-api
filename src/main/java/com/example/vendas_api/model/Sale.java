package com.example.vendas_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.UUID; // Import UUID

@Entity
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // Change type to UUID
    private String itemVendido;
    private Double valorTotal;
    private String formaPagamento; // à vista ou parcelado
    private Integer numeroParcelas;

    public Sale() {
    }

    public Sale(UUID id, String itemVendido, Double valorTotal, String formaPagamento, Integer numeroParcelas) { // Change constructor parameter type
        this.id = id;
        this.itemVendido = itemVendido;
        this.valorTotal = valorTotal;
        this.formaPagamento = formaPagamento;
        this.numeroParcelas = numeroParcelas;
    }

    public UUID getId() { // Change return type
        return id;
    }

    public void setId(UUID id) { // Change parameter type
        this.id = id;
    }

    public String getItemVendido() {
        return itemVendido;
    }

    public void setItemVendido(String itemVendido) {
        this.itemVendido = itemVendido;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Integer getNumeroParcelas() {
        return numeroParcelas;
    }

    public void setNumeroParcelas(Integer numeroParcelas) {
        this.numeroParcelas = numeroParcelas;
    }
}
