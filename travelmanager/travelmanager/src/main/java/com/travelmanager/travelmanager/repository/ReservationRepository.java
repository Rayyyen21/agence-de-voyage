
package com.travelmanager.travelmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travelmanager.travelmanager.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Récupérer les réservations d'un client
    List<Reservation> findByClientId(Long clientId);

    // Récupérer les réservations d'un voyage
    List<Reservation> findByVoyageId(Long voyageId);
}
