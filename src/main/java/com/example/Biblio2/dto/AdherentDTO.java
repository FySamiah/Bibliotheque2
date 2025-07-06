package com.example.Biblio2.dto;

import java.time.LocalDate;

public class AdherentDTO {
    private Long id;
    private String numeroAdherent;
    private String nom;
    private String prenom;
    private String typeAdherent;
    private String adresse;
    private String telephone;
    private String statut;
    private LocalDate dateInscription;
    private Integer quotaActuel;
    private Integer quotaMaximum;
    
    // Constructeurs
    public AdherentDTO() {}
    
    public AdherentDTO(String numeroAdherent, String nom, String prenom, String typeAdherent) {
        this.numeroAdherent = numeroAdherent;
        this.nom = nom;
        this.prenom = prenom;
        this.typeAdherent = typeAdherent;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNumeroAdherent() {
        return numeroAdherent;
    }
    
    public void setNumeroAdherent(String numeroAdherent) {
        this.numeroAdherent = numeroAdherent;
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
    
    public String getTypeAdherent() {
        return typeAdherent;
    }
    
    public void setTypeAdherent(String typeAdherent) {
        this.typeAdherent = typeAdherent;
    }
    
    public String getAdresse() {
        return adresse;
    }
    
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public LocalDate getDateInscription() {
        return dateInscription;
    }
    
    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }
    
    public Integer getQuotaActuel() {
        return quotaActuel;
    }
    
    public void setQuotaActuel(Integer quotaActuel) {
        this.quotaActuel = quotaActuel;
    }
    
    public Integer getQuotaMaximum() {
        return quotaMaximum;
    }
    
    public void setQuotaMaximum(Integer quotaMaximum) {
        this.quotaMaximum = quotaMaximum;
    }
} 