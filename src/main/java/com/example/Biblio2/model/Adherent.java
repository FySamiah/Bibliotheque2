package com.example.Biblio2.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "adherents")
public class Adherent {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "numero_adherent", nullable = false, unique = true)
    private String numeroAdherent;
    
    @Column(name = "nom", nullable = false)
    private String nom;
    
    @Column(name = "prenom", nullable = false)
    private String prenom;
    
    @Column(name = "type_adherent", nullable = false)
    private String typeAdherent; // etudiant, professionnel, anonyme
    
    @Column(name = "adresse")
    private String adresse;
    
    @Column(name = "telephone")
    private String telephone;
    
    @Column(name = "statut", nullable = false)
    private String statut = "actif"; // actif, inactif
    
    @Column(name = "date_inscription", nullable = false)
    private LocalDate dateInscription = LocalDate.now();
    
    @Column(name = "quota_actuel")
    private Integer quotaActuel = 0;
    
    @Column(name = "quota_maximum")
    private Integer quotaMaximum = 5;
    
    @Column(name = "type_adherent")
    private String typeAdherent;

    @Column(name = "quota_actuel")
    private Integer quotaActuel = 0;

    @Column(name = "quota_maximum")
    private Integer quotaMaximum = 5;

    @Column(name = "email")
    private String email;
    
    // Constructeurs
    public Adherent() {}
    
    public Adherent(String numeroAdherent, String nom, String prenom, String typeAdherent) {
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

    public String getTypeAdherent() { return typeAdherent; }
    public void setTypeAdherent(String typeAdherent) { this.typeAdherent = typeAdherent; }
    public Integer getQuotaActuel() { return quotaActuel; }
    public void setQuotaActuel(Integer quotaActuel) { this.quotaActuel = quotaActuel; }
    public Integer getQuotaMaximum() { return quotaMaximum; }
    public void setQuotaMaximum(Integer quotaMaximum) { this.quotaMaximum = quotaMaximum; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
} 