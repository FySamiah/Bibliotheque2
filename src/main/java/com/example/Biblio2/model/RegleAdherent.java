package com.example.Biblio2.model;

import jakarta.persistence.*;

@Entity
@Table(name = "regles_adherents")
public class RegleAdherent {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "type_adherent", nullable = false, unique = true)
    private String typeAdherent; // etudiant, professionnel, anonyme
    
    @Column(name = "quota_maximum", nullable = false)
    private Integer quotaMaximum;
    
    @Column(name = "duree_emprunt_jours", nullable = false)
    private Integer dureeEmpruntJours;
    
    @Column(name = "duree_prolongation_jours")
    private Integer dureeProlongationJours;
    
    @Column(name = "nombre_prolongations_max")
    private Integer nombreProlongationsMax;
    
    @Column(name = "amende_par_jour_retard")
    private Double amendeParJourRetard;
    
    @Column(name = "actif")
    private Boolean actif = true;
    
    // Constructeurs
    public RegleAdherent() {}
    
    public RegleAdherent(String typeAdherent, Integer quotaMaximum, Integer dureeEmpruntJours) {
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