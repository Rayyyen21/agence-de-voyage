package com.travelmanager.travelmanager.entity;


public class ClientResponse {

    private Long id;
    private String nom;
    private String prenom;
    private String email;

    public ClientResponse(Client client) {
        this.id = client.getId();
        this.nom = client.getNom();
        this.prenom = client.getPrenom();
        this.email = client.getEmail();
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }
}