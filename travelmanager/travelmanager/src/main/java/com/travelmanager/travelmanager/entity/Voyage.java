
package com.travelmanager.travelmanager.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Voyage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    private BigDecimal prix;

    private LocalDate dateDepart;

    private LocalDate dateRetour;

    private Integer placesDisponibles;

    @ManyToOne
    @JoinColumn(name = "destination_id")
    private Destination destination;

    public Voyage() {
    }

    public Voyage(String titre, BigDecimal prix,
        LocalDate dateDepart, LocalDate dateRetour,
        Integer placesDisponibles, Destination destination) {
        this.titre = titre;
        this.prix = prix;
        this.dateDepart = dateDepart;
        this.dateRetour = dateRetour;
        this.placesDisponibles = placesDisponibles;
        this.destination = destination;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    public LocalDate getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(LocalDate dateDepart) {
        this.dateDepart = dateDepart;
    }

    public LocalDate getDateRetour() {
        return dateRetour;
    }

    public void setDateRetour(LocalDate dateRetour) {
        this.dateRetour = dateRetour;
    }

   public Integer getPlacesDisponibles() {
    return placesDisponibles;
    }   

    public void setPlacesDisponibles(Integer placesDisponibles) {
    this.placesDisponibles = placesDisponibles;
    }

    public Destination getDestination() {
        return destination;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }
}
