package com.example.Biblio2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class PretDTO {
    
    private Long id;
    
    @NotNull(message = "L'adhérent est obligatoire")
    private Long adherentId;
    
    @NotNull(message = "L'exemplaire est obligatoire")
    private Long exemplaireId;
    
    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;
    
    @NotNull(message = "La date de fin prévue est obligatoire")
    private LocalDate dateFinPrevue;
    
    @Pattern(regexp = "^(domicile|sur_lieu)$", 
             message = "Le type de prêt doit être: domicile ou sur_lieu")
    private String typePret;
    
    private String statut;
    private Integer nombreProlongations;
    private Double amende;
    private LocalDate dateRetourEffective;
    private String notes;
    
    // Informations complémentaires pour l'affichage
    private String adherentNom;
    private String adherentPrenom;
    private String exemplaireCodeBarre;
    private String livreTitre;
    private String livreAuteur;
    
    // Constructeurs
    public PretDTO() {}
    
    public PretDTO(Long adherentId, Long exemplaireId, LocalDate dateDebut, LocalDate dateFinPrevue, String typePret) {
        this.adherentId = adherentId;
        this.exemplaireId = exemplaireId;
        this.dateDebut = dateDebut;
        this.dateFinPrevue = dateFinPrevue;
        this.typePret = typePret;
        this.statut = "en_cours";
        this.nombreProlongations = 0;
        this.amende = 0.0;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getAdherentId() {
        return adherentId;
    }
    
    public void setAdherentId(Long adherentId) {
        this.adherentId = adherentId;
    }
    
    public Long getExemplaireId() {
        return exemplaireId;
    }
    
    public void setExemplaireId(Long exemplaireId) {
        this.exemplaireId = exemplaireId;
    }
    
    public LocalDate getDateDebut() {
        return dateDebut;
    }
    
    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }
    
    public LocalDate getDateFinPrevue() {
        return dateFinPrevue;
    }
    
    public void setDateFinPrevue(LocalDate dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }
    
    public String getTypePret() {
        return typePret;
    }
    
    public void setTypePret(String typePret) {
        this.typePret = typePret;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public Integer getNombreProlongations() {
        return nombreProlongations;
    }
    
    public void setNombreProlongations(Integer nombreProlongations) {
        this.nombreProlongations = nombreProlongations;
    }
    
    public Double getAmende() {
        return amende;
    }
    
    public void setAmende(Double amende) {
        this.amende = amende;
    }
    
    public LocalDate getDateRetourEffective() {
        return dateRetourEffective;
    }
    
    public void setDateRetourEffective(LocalDate dateRetourEffective) {
        this.dateRetourEffective = dateRetourEffective;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public String getAdherentNom() {
        return adherentNom;
    }
    
    public void setAdherentNom(String adherentNom) {
        this.adherentNom = adherentNom;
    }
    
    public String getAdherentPrenom() {
        return adherentPrenom;
    }
    
    public void setAdherentPrenom(String adherentPrenom) {
        this.adherentPrenom = adherentPrenom;
    }
    
    public String getExemplaireCodeBarre() {
        return exemplaireCodeBarre;
    }
    
    public void setExemplaireCodeBarre(String exemplaireCodeBarre) {
        this.exemplaireCodeBarre = exemplaireCodeBarre;
    }
    
    public String getLivreTitre() {
        return livreTitre;
    }
    
    public void setLivreTitre(String livreTitre) {
        this.livreTitre = livreTitre;
    }
    
    public String getLivreAuteur() {
        return livreAuteur;
    }
    
    public void setLivreAuteur(String livreAuteur) {
        this.livreAuteur = livreAuteur;
    }
} 