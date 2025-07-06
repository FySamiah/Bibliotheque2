package com.example.Biblio2.dto;

import jakarta.validation.constraints.*;

public class RegleAdherentDTO {
    
    private Long id;
    
    @NotBlank(message = "Le type d'adhérent est obligatoire")
    @Pattern(regexp = "^(etudiant|professionnel|anonyme)$", 
             message = "Le type d'adhérent doit être: etudiant, professionnel, anonyme")
    private String typeAdherent;
    
    @NotNull(message = "Le quota maximum est obligatoire")
    @Min(value = 1, message = "Le quota maximum doit être au moins 1")
    @Max(value = 20, message = "Le quota maximum ne peut pas dépasser 20")
    private Integer quotaMaximum;
    
    @NotNull(message = "La durée d'emprunt est obligatoire")
    @Min(value = 1, message = "La durée d'emprunt doit être au moins 1 jour")
    @Max(value = 365, message = "La durée d'emprunt ne peut pas dépasser 365 jours")
    private Integer dureeEmpruntJours;
    
    @Min(value = 1, message = "La durée de prolongation doit être au moins 1 jour")
    @Max(value = 30, message = "La durée de prolongation ne peut pas dépasser 30 jours")
    private Integer dureeProlongationJours;
    
    @Min(value = 0, message = "Le nombre de prolongations ne peut pas être négatif")
    @Max(value = 10, message = "Le nombre de prolongations ne peut pas dépasser 10")
    private Integer nombreProlongationsMax;
    
    @DecimalMin(value = "0.0", message = "L'amende ne peut pas être négative")
    @DecimalMax(value = "10.0", message = "L'amende ne peut pas dépasser 10€ par jour")
    private Double amendeParJourRetard;
    
    private Boolean actif = true;
    
    // Constructeurs
    public RegleAdherentDTO() {}
    
    public RegleAdherentDTO(String typeAdherent, Integer quotaMaximum, Integer dureeEmpruntJours) {
        this.typeAdherent = typeAdherent;
        this.quotaMaximum = quotaMaximum;
        this.dureeEmpruntJours = dureeEmpruntJours;
        this.dureeProlongationJours = 7;
        this.nombreProlongationsMax = 2;
        this.amendeParJourRetard = 0.50;
        this.actif = true;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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
    
    public Integer getDureeEmpruntJours() {
        return dureeEmpruntJours;
    }
    
    public void setDureeEmpruntJours(Integer dureeEmpruntJours) {
        this.dureeEmpruntJours = dureeEmpruntJours;
    }
    
    public Integer getDureeProlongationJours() {
        return dureeProlongationJours;
    }
    
    public void setDureeProlongationJours(Integer dureeProlongationJours) {
        this.dureeProlongationJours = dureeProlongationJours;
    }
    
    public Integer getNombreProlongationsMax() {
        return nombreProlongationsMax;
    }
    
    public void setNombreProlongationsMax(Integer nombreProlongationsMax) {
        this.nombreProlongationsMax = nombreProlongationsMax;
    }
    
    public Double getAmendeParJourRetard() {
        return amendeParJourRetard;
    }
    
    public void setAmendeParJourRetard(Double amendeParJourRetard) {
        this.amendeParJourRetard = amendeParJourRetard;
    }
    
    public Boolean getActif() {
        return actif;
    }
    
    public void setActif(Boolean actif) {
        this.actif = actif;
    }
} 