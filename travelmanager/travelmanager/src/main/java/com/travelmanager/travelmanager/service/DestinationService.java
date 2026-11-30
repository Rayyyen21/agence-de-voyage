
package com.travelmanager.travelmanager.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.travelmanager.travelmanager.entity.Destination;
import com.travelmanager.travelmanager.repository.DestinationRepository;

@Service
public class DestinationService {

    private final DestinationRepository destinationRepository;

    public DestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    // Récupérer toutes les destinations
    public List<Destination> getAllDestinations() {
        return destinationRepository.findAll();
    }

    // Récupérer une destination par ID
    public Optional<Destination> getDestinationById(Long id) {
        return destinationRepository.findById(id);
    }

    // Ajouter une destination
    public Destination addDestination(Destination destination) {
        return destinationRepository.save(destination);
    }

    // Modifier une destination
    public Destination updateDestination(Long id, Destination newDestination) {
        Destination destination = destinationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destination introuvable"));

        destination.setPays(newDestination.getPays());
        destination.setVille(newDestination.getVille());
        destination.setDescription(newDestination.getDescription());
        destination.setImage(newDestination.getImage());

        return destinationRepository.save(destination);
    }

    // Supprimer une destination
    public void deleteDestination(Long id) {
        destinationRepository.deleteById(id);
    }
}
