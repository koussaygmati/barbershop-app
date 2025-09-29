package com.barbershop.backend.service;

import com.barbershop.backend.entity.Client;
import com.barbershop.backend.repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientService {
    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public Client register(Client client) {
        return repo.save(client);
    }

    public List<Client> getClientsByCity(String city) {
        return repo.findByCity(city);
    }

    public List<Client> getAllClients() {
        return repo.findAll();
    }
}
