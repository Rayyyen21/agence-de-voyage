
package com.travelmanager.travelmanager.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.travelmanager.travelmanager.entity.Client;
import com.travelmanager.travelmanager.entity.Reservation;
import com.travelmanager.travelmanager.entity.Voyage;
import com.travelmanager.travelmanager.repository.ClientRepository;
import com.travelmanager.travelmanager.repository.ReservationRepository;
import com.travelmanager.travelmanager.repository.VoyageRepository;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final VoyageRepository voyageRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            ClientRepository clientRepository,
            VoyageRepository voyageRepository) {

        this.reservationRepository = reservationRepository;
        this.clientRepository = clientRepository;
        this.voyageRepository = voyageRepository;
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Réservation introuvable"));
    }

    public List<Reservation> getReservationsByClient(Long clientId) {
        return reservationRepository.findByClientId(clientId);
    }

    public List<Reservation> getReservationsByVoyage(Long voyageId) {
        return reservationRepository.findByVoyageId(voyageId);
    }

    // Ajouter une réservation
    @Transactional
    public Reservation addReservation(Reservation reservation) {

        if (reservation.getNombrePersonnes() <= 0) {
            throw new RuntimeException(
                    "Le nombre de personnes doit être supérieur à 0");
        }

        if (reservation.getClient() == null ||
                reservation.getClient().getId() == null) {
            throw new RuntimeException("Client obligatoire");
        }

        if (reservation.getVoyage() == null ||
                reservation.getVoyage().getId() == null) {
            throw new RuntimeException("Voyage obligatoire");
        }

        Long clientId = reservation.getClient().getId();

        Client client = clientRepository.findById(clientId)
                .orElseThrow(() ->
                        new RuntimeException("Client introuvable"));

        Long voyageId = reservation.getVoyage().getId();

        Voyage voyage = voyageRepository.findById(voyageId)
                .orElseThrow(() ->
                        new RuntimeException("Voyage introuvable"));

        Integer placesDisponibles = voyage.getPlacesDisponibles();

        if (placesDisponibles == null ||
                placesDisponibles < reservation.getNombrePersonnes()) {
            throw new RuntimeException("Places disponibles insuffisantes");
        }

        voyage.setPlacesDisponibles(
                placesDisponibles - reservation.getNombrePersonnes());

        voyageRepository.save(voyage);

        reservation.setClient(client);
        reservation.setVoyage(voyage);
        reservation.setDateReservation(LocalDate.now());
        reservation.setStatut("CONFIRMEE");

        return reservationRepository.save(reservation);
    }

    // Supprimer une réservation
    @Transactional
    public void deleteReservation(Long id) {

        Reservation reservation = getReservationById(id);

        // Ne pas restituer les places une deuxième fois
        if (!"ANNULEE".equals(reservation.getStatut())) {
            Voyage voyage = reservation.getVoyage();

            voyage.setPlacesDisponibles(
                    voyage.getPlacesDisponibles()
                            + reservation.getNombrePersonnes());

            voyageRepository.save(voyage);
        }

        reservationRepository.delete(reservation);
    }

    // Modifier une réservation
    @Transactional
    public Reservation updateReservation(Long id, int newNombrePersonnes) {

        if (newNombrePersonnes <= 0) {
            throw new RuntimeException("Nombre de personnes invalide");
        }

        Reservation reservation = getReservationById(id);

        if ("ANNULEE".equals(reservation.getStatut())) {
            throw new RuntimeException(
                    "Impossible de modifier une réservation annulée");
        }

        Voyage voyage = reservation.getVoyage();

        int difference =
                newNombrePersonnes - reservation.getNombrePersonnes();

        Integer placesDisponibles = voyage.getPlacesDisponibles();

        if (difference > 0 &&
                (placesDisponibles == null || difference > placesDisponibles)) {
            throw new RuntimeException("Pas assez de places disponibles");
        }

        voyage.setPlacesDisponibles(placesDisponibles - difference);

        reservation.setNombrePersonnes(newNombrePersonnes);

        voyageRepository.save(voyage);

        return reservationRepository.save(reservation);
    }

    // Annuler une réservation
    @Transactional
    public Reservation cancelReservation(Long id) {

        Reservation reservation = getReservationById(id);

        if ("ANNULEE".equals(reservation.getStatut())) {
            throw new RuntimeException("Réservation déjà annulée");
        }

        Voyage voyage = reservation.getVoyage();

        voyage.setPlacesDisponibles(
                voyage.getPlacesDisponibles()
                        + reservation.getNombrePersonnes());

        voyageRepository.save(voyage);

        reservation.setStatut("ANNULEE");

        return reservationRepository.save(reservation);
    }
}
