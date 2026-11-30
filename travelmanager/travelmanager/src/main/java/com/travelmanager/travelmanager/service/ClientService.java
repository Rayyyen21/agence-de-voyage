
package com.travelmanager.travelmanager.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.travelmanager.travelmanager.entity.Client;
import com.travelmanager.travelmanager.entity.Role;
import com.travelmanager.travelmanager.repository.ClientRepository;
@Service
public class ClientService {
    private final PasswordEncoder passwordEncoder;
    
    private final ClientRepository clientRepository;
    public Client login(String email, String motDePasse) {

    Client client = clientRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect"));

    if (!passwordEncoder.matches(motDePasse, client.getMotDePasse())) {
        throw new RuntimeException("Email ou mot de passe incorrect");
    }

    return client;
}
   public ClientService(ClientRepository clientRepository,
    PasswordEncoder passwordEncoder) {
    this.clientRepository = clientRepository;
    this.passwordEncoder = passwordEncoder;
}

    // Récupérer tous les clients
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // Récupérer un client par ID
    public Client getClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
    }

    // Ajouter un client
   public Client addClient(Client client) {

    if (clientRepository.existsByEmail(client.getEmail())) {
        throw new RuntimeException("Email already exists");
    }

    client.setRole(Role.CLIENT);

    client.setMotDePasse(
            passwordEncoder.encode(client.getMotDePasse())
    );

    return clientRepository.save(client);
}

    // Modifier un client
   public Client updateClient(Long id, Client client) {

    Client existingClient = clientRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Client not found"));

    existingClient.setNom(client.getNom());
    existingClient.setPrenom(client.getPrenom());
    existingClient.setEmail(client.getEmail());

    if (client.getMotDePasse() != null &&
            !client.getMotDePasse().isBlank()) {

        existingClient.setMotDePasse(
            passwordEncoder.encode(client.getMotDePasse())
        );
    }

    return clientRepository.save(existingClient);
}

    // Supprimer un client
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }
}
