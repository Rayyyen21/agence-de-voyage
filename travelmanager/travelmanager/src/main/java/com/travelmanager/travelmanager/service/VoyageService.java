
package com.travelmanager.travelmanager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.travelmanager.travelmanager.entity.Voyage;
import com.travelmanager.travelmanager.repository.VoyageRepository;

@Service
public class VoyageService {

    private final VoyageRepository voyageRepository;

    public VoyageService(VoyageRepository voyageRepository) {
        this.voyageRepository = voyageRepository;
    }

    // Récupérer tous les voyages
    public List<Voyage> getAllVoyages() {
        return voyageRepository.findAll();
    }

    // Récupérer un voyage par ID
    public Voyage getVoyageById(Long id) {
        return voyageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voyage introuvable"));
    }

    // Ajouter un voyage
    public Voyage addVoyage(Voyage voyage) {
        return voyageRepository.save(voyage);
    }

    // Modifier un voyage
    public Voyage updateVoyage(Long id, Voyage newVoyage) {

        Voyage voyage = getVoyageById(id);

        voyage.setTitre(newVoyage.getTitre());
        voyage.setPrix(newVoyage.getPrix());
        voyage.setDateDepart(newVoyage.getDateDepart());
        voyage.setDateRetour(newVoyage.getDateRetour());
        voyage.setPlacesDisponibles(newVoyage.getPlacesDisponibles());
        voyage.setDestination(newVoyage.getDestination());

        return voyageRepository.save(voyage);
    }

    // Supprimer un voyage
    public void deleteVoyage(Long id) {
        voyageRepository.deleteById(id);
    }
}
