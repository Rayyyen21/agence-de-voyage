
package com.travelmanager.travelmanager.entity;

public class LoginResponse {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String role;
    private String message;
    private String token;

    public LoginResponse(Client client, String token) {
        this.id = client.getId();
        this.nom = client.getNom();
        this.prenom = client.getPrenom();
        this.email = client.getEmail();
        this.role = client.getRole().name();
        this.message = "Connexion réussie";
        this.token = token;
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

    public String getRole() {
        return role;
    }

    public String getMessage() {
        return message;
    }

    public String getToken() {
        return token;
    }
}
