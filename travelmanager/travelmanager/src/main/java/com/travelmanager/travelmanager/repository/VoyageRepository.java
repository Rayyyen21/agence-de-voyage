
package com.travelmanager.travelmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travelmanager.travelmanager.entity.Voyage;

public interface VoyageRepository extends JpaRepository<Voyage, Long> {

}
