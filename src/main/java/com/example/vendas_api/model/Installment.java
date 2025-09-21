package com.example.vendas_api.model;

import jakarta.persistence.*;
import java.util.Date;
import java.util.UUID; // Import UUID

@Entity
public class Installment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // Change type to UUID
    private Integer numeroParcela;
    private Double valorParcela;
    private Date dataVencimento;
    private String status; // pago/pendente

    @ManyToOne // Temporarily commented out
    @JoinColumn(name = "sale_id") // Temporarily commented out
    private Sale sale;

    public Installment() {
    }

    public Installment(UUID id, Integer numeroParcela, Double valorParcela, Date dataVencimento, String status, Sale sale) { // Change constructor parameter type
        this.id = id;
        this.numeroParcela = numeroParcela;
        this.valorParcela = valorParcela;
        this.dataVencimento = dataVencimento;
        this.status = status;
        this.sale = sale;
    }

    public UUID getId() { // Change return type
        return id;
    }

    public void setId(UUID id) { // Change parameter type
        this.id = id;
    }

    public Integer getNumeroParcela() {
        return numeroParcela;
    }

    public void setNumeroParcela(Integer numeroParcela) {
        this.numeroParcela = numeroParcela;
    }

    public Double getValorParcela() {
        return valorParcela;
    }

    public void setValorParcela(Double valorParcela) {
        this.valorParcela = valorParcela;
    }

    public Date getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(Date dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }
}
