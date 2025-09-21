package com.example.vendas_api.sales;

import com.example.vendas_api.model.Sale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID; // Import UUID

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private static final Logger log = LoggerFactory.getLogger(SaleController.class);

    @Autowired
    private SaleService saleService;

    @GetMapping
    public ResponseEntity<List<Sale>> getAllSales() {
        log.info("Getting all sales");
        return ResponseEntity.ok(saleService.getAllSales());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sale> getSaleById(@PathVariable UUID id) {
        log.info("Getting sale by id: {}", id);
        return saleService.getSaleById(id)
                .map(sale -> {
                    log.info("Sale found: {}", sale);
                    return ResponseEntity.ok(sale);
                })
                .orElseGet(() -> {
                    log.warn("Sale with id {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    public ResponseEntity<Sale> createSale(@RequestBody SaleCreateRequest saleRequest) {
        log.info("Creating sale: {}", saleRequest.itemVendido());
        Sale createdSale = saleService.createSale(saleRequest);
        log.info("Sale created: {}", createdSale);
        return ResponseEntity.ok(createdSale);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sale> updateSale(@PathVariable UUID id, @RequestBody SaleUpdateRequest saleRequest) {
        log.info("Updating sale with id {}: {}", id, saleRequest.itemVendido());
        Sale updatedSale = saleService.updateSale(id, saleRequest);
        log.info("Sale updated: {}", updatedSale);
        return ResponseEntity.ok(updatedSale);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable UUID id) {
        log.info("Deleting sale with id: {}", id);
        saleService.deleteSale(id);
        log.info("Sale with id {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    public record SaleCreateRequest(String itemVendido, Double valorTotal, String formaPagamento, Integer numeroParcelas) {}
    public record SaleUpdateRequest(String itemVendido, Double valorTotal, String formaPagamento, Integer numeroParcelas) {}
}

