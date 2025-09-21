package com.example.vendas_api.clients;

import com.example.vendas_api.model.Client;
import com.example.vendas_api.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID; // Import UUID

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<Client> getClientById(UUID id) { // Change type to UUID
        return clientRepository.findById(id);
    }

    public Client createClient(ClientController.ClientCreateRequest clientRequest) {
        Client client = new Client();
        client.setTelefone(clientRequest.telefone());
        client.setCpfCnpj(clientRequest.cpfCnpj());
        client.setNome(clientRequest.nome());
        client.setEmail(clientRequest.email());
        client.setId(null); // Ensure ID is null for creation
        return clientRepository.save(client);
    }

    public Client updateClient(UUID id, ClientController.ClientUpdateRequest clientRequest) {
        return clientRepository.findById(id)
                .map(existingClient -> {
                    existingClient.setNome(clientRequest.nome());
                    existingClient.setCpfCnpj(clientRequest.cpfCnpj());
                    existingClient.setEmail(clientRequest.email());
                    existingClient.setTelefone(clientRequest.telefone());
                    return clientRepository.save(existingClient);
                })
                .orElse(null);
    }

    public void deleteClient(UUID id) {
        clientRepository.deleteById(id);
    }
}
