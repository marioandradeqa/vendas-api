package com.example.vendas_api.installments;

import com.example.vendas_api.model.Installment;
import com.example.vendas_api.model.Sale;
import com.example.vendas_api.repository.InstallmentRepository;
import com.example.vendas_api.repository.SaleRepository; // Import SaleRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID; // Import UUID

@Service
public class InstallmentService {

    @Autowired
    private InstallmentRepository installmentRepository;

    @Autowired
    private SaleRepository saleRepository; // Inject SaleRepository

    public List<Installment> getAllInstallments() {
        return installmentRepository.findAll();
    }

    public Optional<Installment> getInstallmentById(UUID id) {
        return installmentRepository.findById(id);
    }

    public Installment createInstallment(InstallmentController.InstallmentCreateRequest installmentRequest) {
        Installment installment = new Installment();
        installment.setNumeroParcela(installmentRequest.numeroParcela());
        installment.setValorParcela(installmentRequest.valorParcela());
        installment.setDataVencimento(installmentRequest.dataVencimento());
        installment.setStatus(installmentRequest.status());
        installment.setId(null); // Ensure ID is null for creation

        // Fetch Sale entity
        Sale sale = saleRepository.findById(installmentRequest.saleId())
                .orElseThrow(() -> new RuntimeException("Sale not found with ID: " + installmentRequest.saleId()));
        installment.setSale(sale);

        return installmentRepository.save(installment);
    }

    public Installment updateInstallment(UUID id, InstallmentController.InstallmentUpdateRequest installmentRequest) {
        return installmentRepository.findById(id)
                .map(existingInstallment -> {
                    existingInstallment.setNumeroParcela(installmentRequest.numeroParcela());
                    existingInstallment.setValorParcela(installmentRequest.valorParcela());
                    existingInstallment.setDataVencimento(installmentRequest.dataVencimento());
                    existingInstallment.setStatus(installmentRequest.status());

                    // Fetch Sale entity if saleId is provided
                    if (installmentRequest.saleId() != null) {
                        Sale sale = saleRepository.findById(installmentRequest.saleId())
                                .orElseThrow(() -> new RuntimeException("Sale not found with ID: " + installmentRequest.saleId()));
                        existingInstallment.setSale(sale);
                    }
                    return installmentRepository.save(existingInstallment);
                })
                .orElse(null);
    }

    public void deleteInstallment(UUID id) {
        installmentRepository.deleteById(id);
    }
}
