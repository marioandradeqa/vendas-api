package com.example.vendas_api.sales;

import com.example.vendas_api.model.Sale;
import com.example.vendas_api.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID; // Import UUID

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public Optional<Sale> getSaleById(UUID id) {
        return saleRepository.findById(id);
    }

    public Sale createSale(SaleController.SaleCreateRequest saleRequest) {
        Sale sale = new Sale();
        sale.setItemVendido(saleRequest.itemVendido());
        sale.setValorTotal(saleRequest.valorTotal());
        sale.setFormaPagamento(saleRequest.formaPagamento());
        sale.setNumeroParcelas(saleRequest.numeroParcelas());
        sale.setId(null); // Ensure ID is null for creation
        return saleRepository.save(sale);
    }

    public Sale updateSale(UUID id, SaleController.SaleUpdateRequest saleRequest) {
        return saleRepository.findById(id)
                .map(existingSale -> {
                    existingSale.setItemVendido(saleRequest.itemVendido());
                    existingSale.setValorTotal(saleRequest.valorTotal());
                    existingSale.setFormaPagamento(saleRequest.formaPagamento());
                    existingSale.setNumeroParcelas(saleRequest.numeroParcelas());
                    return saleRepository.save(existingSale);
                })
                .orElse(null);
    }

    public void deleteSale(UUID id) {
        saleRepository.deleteById(id);
    }
}
