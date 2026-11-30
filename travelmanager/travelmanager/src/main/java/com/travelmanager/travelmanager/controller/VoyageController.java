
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

import com.travelmanager.travelmanager.entity.Voyage;
import com.travelmanager.travelmanager.service.VoyageService;

@RestController
@RequestMapping("/api/voyages")
@CrossOrigin(origins = "http://localhost:4200")
public class VoyageController {

    private final VoyageService voyageService;

    public VoyageController(VoyageService voyageService) {
        this.voyageService = voyageService;
    }

    // GET : récupérer tous les voyages
    @GetMapping
    public List<Voyage> getAllVoyages() {
        return voyageService.getAllVoyages();
    }

    // GET : récupérer un voyage par ID
    @GetMapping("/{id}")
    public Voyage getVoyageById(@PathVariable Long id) {
        return voyageService.getVoyageById(id);
    }

    // POST : ajouter un voyage
    @PostMapping
    public Voyage addVoyage(@RequestBody Voyage voyage) {
        return voyageService.addVoyage(voyage);
    }

    // PUT : modifier un voyage
    @PutMapping("/{id}")
    public Voyage updateVoyage(
            @PathVariable Long id,
            @RequestBody Voyage voyage) {
        return voyageService.updateVoyage(id, voyage);
    }

    // DELETE : supprimer un voyage
    @DeleteMapping("/{id}")
    public void deleteVoyage(@PathVariable Long id) {
        voyageService.deleteVoyage(id);
    }
}
