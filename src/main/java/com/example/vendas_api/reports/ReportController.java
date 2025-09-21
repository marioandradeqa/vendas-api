package com.example.vendas_api.reports;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private static final Logger log = LoggerFactory.getLogger(ReportController.class);

    @Autowired
    private ReportService reportService;

    @GetMapping("/sales-by-period")
    public ResponseEntity<String> getSalesByPeriodReport() {
        log.info("Generating sales by period report");
        String report = reportService.generateSalesByPeriodReport();
        log.info("Sales by period report generated");
        return ResponseEntity.ok(report);
    }

    @GetMapping("/received-vs-pending")
    public ResponseEntity<String> getReceivedVsPendingReport() {
        log.info("Generating received vs pending report");
        String report = reportService.generateReceivedVsPendingReport();
        log.info("Received vs pending report generated");
        return ResponseEntity.ok(report);
    }

    // Outros endpoints para relatórios
}
