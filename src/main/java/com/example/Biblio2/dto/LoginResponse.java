package com.example.Biblio2.dto;

public class LoginResponse {
    private boolean success;
    private String message;
    private String typeUtilisateur; // "ADHERENT" ou "BIBLIOTHECAIRE"
    private String nom;
    private String prenom;
    private String identifiant; // numeroAdherent ou matricule
    
    // Constructeurs
    public LoginResponse() {}
    
    public LoginResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    
    public LoginResponse(boolean success, String message, String typeUtilisateur, String nom, String prenom, String identifiant) {
        this.success = success;
        this.message = message;
        this.typeUtilisateur = typeUtilisateur;
        this.nom = nom;
        this.prenom = prenom;
        this.identifiant = identifiant;
    }
    
    // Getters et Setters
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getTypeUtilisateur() {
        return typeUtilisateur;
    }
    
    public void setTypeUtilisateur(String typeUtilisateur) {
        this.typeUtilisateur = typeUtilisateur;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getIdentifiant() {
        return identifiant;
    }
    
    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }
} 