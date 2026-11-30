
package com.travelmanager.travelmanager.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.travelmanager.travelmanager.entity.Client;
import com.travelmanager.travelmanager.entity.Reservation;
import com.travelmanager.travelmanager.service.ReservationService;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role -> role.equals("ROLE_ADMIN"));
    }

    private Client getCurrentClient(Authentication authentication) {
        return (Client) authentication.getPrincipal();
    }

    private void checkOwnership(Long reservationId, Authentication authentication) {
        if (!isAdmin(authentication)) {
            Client currentClient = getCurrentClient(authentication);

            Reservation reservation =
                    reservationService.getReservationById(reservationId);

            if (!reservation.getClient().getId().equals(currentClient.getId())) {
                throw new RuntimeException(
                        "Accès refusé : cette réservation ne vous appartient pas");
            }
        }
    }

    // ADMIN: toutes les réservations
    // CLIENT: uniquement ses propres réservations
    @GetMapping
    public List<Reservation> getAllReservations(Authentication authentication) {

        if (isAdmin(authentication)) {
            return reservationService.getAllReservations();
        }

        Client currentClient = getCurrentClient(authentication);

        return reservationService.getReservationsByClient(currentClient.getId());
    }

    // Récupérer une réservation par ID
    @GetMapping("/{id}")
    public Reservation getReservationById(
            @PathVariable Long id,
            Authentication authentication) {

        checkOwnership(id, authentication);

        return reservationService.getReservationById(id);
    }

    // Récupérer les réservations d'un client
    @GetMapping("/client/{clientId}")
    public List<Reservation> getReservationsByClient(
            @PathVariable Long clientId,
            Authentication authentication) {

        if (!isAdmin(authentication)) {
            Client currentClient = getCurrentClient(authentication);

            if (!currentClient.getId().equals(clientId)) {
                throw new RuntimeException("Accès refusé");
            }
        }

        return reservationService.getReservationsByClient(clientId);
    }

    // ADMIN uniquement : réservations d'un voyage
    @GetMapping("/voyage/{voyageId}")
    public List<Reservation> getReservationsByVoyage(
            @PathVariable Long voyageId,
            Authentication authentication) {

        if (!isAdmin(authentication)) {
            throw new RuntimeException("Accès réservé à l'administrateur");
        }

        return reservationService.getReservationsByVoyage(voyageId);
    }

    // Ajouter une réservation
    @PostMapping
    public Reservation addReservation(
            @RequestBody Reservation reservation,
            Authentication authentication) {

        // Un client ne peut réserver que pour lui-même
        if (!isAdmin(authentication)) {
            Client currentClient = getCurrentClient(authentication);
            reservation.setClient(currentClient);
        }

        return reservationService.addReservation(reservation);
    }

    // Supprimer une réservation
    @DeleteMapping("/{id}")
    public void deleteReservation(
            @PathVariable Long id,
            Authentication authentication) {

        checkOwnership(id, authentication);

        reservationService.deleteReservation(id);
    }

    // Modifier le nombre de personnes
    @PutMapping("/{id}")
    public Reservation updateReservation(
            @PathVariable Long id,
            @RequestParam int nombrePersonnes,
            Authentication authentication) {

        checkOwnership(id, authentication);

        return reservationService.updateReservation(id, nombrePersonnes);
    }

    // Annuler une réservation
    @PutMapping("/{id}/cancel")
    public Reservation cancelReservation(
            @PathVariable Long id,
            Authentication authentication) {

        checkOwnership(id, authentication);

        return reservationService.cancelReservation(id);
    }
}
