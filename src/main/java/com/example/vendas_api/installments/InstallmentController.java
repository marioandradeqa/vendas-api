package com.example.vendas_api.installments;

import com.example.vendas_api.model.Installment;
import com.example.vendas_api.model.Sale; // Import Sale
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date; // Import Date
import java.util.List;
import java.util.UUID; // Import UUID

@RestController
@RequestMapping("/api/installments")
public class InstallmentController {

    private static final Logger log = LoggerFactory.getLogger(InstallmentController.class);

    @Autowired
    private InstallmentService installmentService;

    @GetMapping
    public ResponseEntity<List<Installment>> getAllInstallments() {
        log.info("Getting all installments");
        return ResponseEntity.ok(installmentService.getAllInstallments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Installment> getInstallmentById(@PathVariable UUID id) {
        log.info("Getting installment by id: {}", id);
        return installmentService.getInstallmentById(id)
                .map(installment -> {
                    log.info("Installment found: {}", installment);
                    return ResponseEntity.ok(installment);
                })
                .orElseGet(() -> {
                    log.warn("Installment with id {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    public ResponseEntity<Installment> createInstallment(@RequestBody InstallmentCreateRequest installmentRequest) {
        log.info("Creating installment for sale ID: {}", installmentRequest.saleId());
        Installment createdInstallment = installmentService.createInstallment(installmentRequest);
        log.info("Installment created: {}", createdInstallment);
        return ResponseEntity.ok(createdInstallment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Installment> updateInstallment(@PathVariable UUID id, @RequestBody InstallmentUpdateRequest installmentRequest) {
        log.info("Updating installment with id {}: {}", id, installmentRequest.saleId());
        Installment updatedInstallment = installmentService.updateInstallment(id, installmentRequest);
        log.info("Installment updated: {}", updatedInstallment);
        return ResponseEntity.ok(updatedInstallment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstallment(@PathVariable UUID id) {
        log.info("Deleting installment with id: {}", id);
        installmentService.deleteInstallment(id);
        log.info("Installment with id {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    public record InstallmentCreateRequest(Integer numeroParcela, Double valorParcela, Date dataVencimento, String status, UUID saleId) {}
    public record InstallmentUpdateRequest(Integer numeroParcela, Double valorParcela, Date dataVencimento, String status, UUID saleId) {}
}
