package com.barbershop.backend.controller;

import com.barbershop.backend.entity.Client;
import com.barbershop.backend.service.ClientService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "*")
public class ClientController {
    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Client register(@RequestBody Client client) {
        return service.register(client);
    }

    @GetMapping("/city/{city}")
    public List<Client> getByCity(@PathVariable String city) {
        return service.getClientsByCity(city);
    }

    @GetMapping
    public List<Client> getAll() {
        return service.getAllClients();
    }
}
