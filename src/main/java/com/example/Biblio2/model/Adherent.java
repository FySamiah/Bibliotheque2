package com.example.Biblio2.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "adherents")
public class Adherent {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "utilisateur_id", referencedColumnName = "id")
    private Utilisateur utilisateur;
    
    @Column(name = "numero_adherent", unique = true, nullable = false)
    private String numeroAdherent;
    
    @Column(name = "nom", nullable = false)
    private String nom;
    
    @Column(name = "prenom", nullable = false)
    private String prenom;
    
    @Column(name = "adresse")
    private String adresse;
    
    @Column(name = "telephone")
    private String telephone;
    
    @Column(name = "date_inscription")
    private LocalDate dateInscription;
    
    @Column(name = "statut")
    private String statut;
    
    @Column(name = "type_adherent")
    private String typeAdherent; // etudiant, professionnel, anonyme
    
    @Column(name = "quota_maximum")
    private Integer quotaMaximum;
    
    @Column(name = "quota_actuel")
    private Integer quotaActuel;
    
    // Constructeurs
    public Adherent() {}
    
    public Adherent(Utilisateur utilisateur, String numeroAdherent, String nom, String prenom) {
        this.utilisateur = utilisateur;
        this.numeroAdherent = numeroAdherent;
        this.nom = nom;
        this.prenom = prenom;
        this.dateInscription = LocalDate.now();
        this.statut = "actif";
        this.typeAdherent = "anonyme";
        this.quotaMaximum = 3;
        this.quotaActuel = 0;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Utilisateur getUtilisateur() {
        return utilisateur;
    }
    
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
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
    
    public LocalDate getDateInscription() {
        return dateInscription;
    }
    
    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public String getTypeAdherent() {
        return typeAdherent;
    }
    
    public void setTypeAdherent(String typeAdherent) {
        this.typeAdherent = typeAdherent;
    }
    
    public Integer getQuotaMaximum() {
        return quotaMaximum;
    }
    
    public void setQuotaMaximum(Integer quotaMaximum) {
        this.quotaMaximum = quotaMaximum;
    }
    
    public Integer getQuotaActuel() {
        return quotaActuel;
    }
    
    public void setQuotaActuel(Integer quotaActuel) {
        this.quotaActuel = quotaActuel;
    }
} 