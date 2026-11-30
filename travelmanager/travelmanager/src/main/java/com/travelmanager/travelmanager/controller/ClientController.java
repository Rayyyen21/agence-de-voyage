
package com.travelmanager.travelmanager.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelmanager.travelmanager.entity.Client;
import com.travelmanager.travelmanager.entity.ClientResponse;
import com.travelmanager.travelmanager.service.ClientService;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "http://localhost:4200")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    // Convert Client to ClientResponse
    private ClientResponse toResponse(Client client) {
        return new ClientResponse(client);
    }

    // GET: Retrieve all clients
    @GetMapping
    public List<ClientResponse> getAllClients() {
        return clientService.getAllClients()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // GET: Retrieve a client by ID
    @GetMapping("/{id}")
    public ClientResponse getClientById(@PathVariable Long id) {
        return toResponse(clientService.getClientById(id));
    }

    // POST: Register a client
    @PostMapping
    public ClientResponse addClient(@RequestBody Client client) {
        return toResponse(clientService.addClient(client));
    }

    // PUT: Update a client
    @PutMapping("/{id}")
    public ClientResponse updateClient(
            @PathVariable Long id,
            @RequestBody Client client) {

        return toResponse(clientService.updateClient(id, client));
    }

    // DELETE: Delete a client
    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
    }
}
