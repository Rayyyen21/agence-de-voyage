
package com.travelmanager.travelmanager.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travelmanager.travelmanager.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

    // Rechercher un client par email
    Optional<Client> findByEmail(String email);

    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);
}
