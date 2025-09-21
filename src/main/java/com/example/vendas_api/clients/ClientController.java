package com.example.vendas_api.clients;

import com.example.vendas_api.model.Client;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID; // Import UUID

@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
public class ClientController {

    private static final Logger log = LoggerFactory.getLogger(ClientController.class);

    @Autowired
    private ClientService clientService;

    @GetMapping
    public ResponseEntity<List<Client>> getAllClients() {
        log.info("Getting all clients");
        return ResponseEntity.ok(clientService.getAllClients());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable UUID id) {
        log.info("Getting client by id: {}", id);
        return clientService.getClientById(id)
                .map(client -> {
                    log.info("Client found: {}", client);
                    return ResponseEntity.ok(client);
                })
                .orElseGet(() -> {
                    log.warn("Client with id {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody ClientCreateRequest clientRequest) {
        log.info("Creating client: {}", clientRequest.nome());
        Client createdClient = clientService.createClient(clientRequest);
        log.info("Client created: {}", createdClient);
        return ResponseEntity.ok(createdClient);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Client> updateClient(@PathVariable UUID id, @RequestBody ClientUpdateRequest clientRequest) {
        log.info("Updating client with id {}: {}", id, clientRequest.nome());
        Client updatedClient = clientService.updateClient(id, clientRequest);
        log.info("Client updated: {}", updatedClient);
        return ResponseEntity.ok(updatedClient);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable UUID id) {
        log.info("Deleting client with id: {}", id);
        clientService.deleteClient(id);
        log.info("Client with id {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    public record ClientCreateRequest(String telefone, String cpfCnpj, String nome, String email) {}
    public record ClientUpdateRequest(String telefone, String cpfCnpj, String nome, String email) {}
}
