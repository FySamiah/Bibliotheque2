package com.example.Biblio2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class AdherentDTO {
    
    private Long id;
    
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    
    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;
    
    @NotBlank(message = "Le login est obligatoire")
    private String login;
    
    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères")
    private String motDePasse;
    
    @Email(message = "L'email doit être valide")
    private String email;
    
    private String adresse;
    private String telephone;
    
    @Pattern(regexp = "^(etudiant|professionnel|anonyme)$", 
             message = "Le type d'adhérent doit être: etudiant, professionnel, anonyme")
    private String typeAdherent;
    
    @Min(value = 1, message = "Le quota maximum doit être positif")
    private Integer quotaMaximum;
    
    @Min(value = 0, message = "Le quota actuel doit être positif ou zéro")
    private Integer quotaActuel;
    
    private LocalDate dateInscription;
    private String statut;
    
    // Constructeurs
    public AdherentDTO() {}
    
    public AdherentDTO(String nom, String prenom, String login, String motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.motDePasse = motDePasse;
        this.typeAdherent = "anonyme";
        this.quotaMaximum = 3;
        this.quotaActuel = 0;
        this.statut = "actif";
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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
    
    public String getLogin() {
        return login;
    }
    
    public void setLogin(String login) {
        this.login = login;
    }
    
    public String getMotDePasse() {
        return motDePasse;
    }
    
    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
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
} 