package com.example.Biblio2.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "regles_adherents")
public class RegleAdherent {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "type_adherent", nullable = false, unique = true)
    private String typeAdherent;
    
    @Column(name = "duree_emprunt_jours", nullable = false)
    private Integer dureeEmpruntJours;
    
    @Column(name = "nombre_prolongations_max", nullable = false)
    private Integer nombreProlongationsMax;
    
    @Column(name = "duree_prolongation_jours", nullable = false)
    private Integer dureeProlongationJours;
    
    @Column(name = "amende_par_jour", nullable = false, precision = 10, scale = 2)
    private BigDecimal amendeParJour;
    
    @Column(name = "quota_maximum", nullable = false)
    private Integer quotaMaximum;
    
    // Constructeurs
    public RegleAdherent() {}
    
    public RegleAdherent(String typeAdherent) {
        this.typeAdherent = typeAdherent;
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
    
    public Integer getDureeEmpruntJours() {
        return dureeEmpruntJours;
    }
    
    public void setDureeEmpruntJours(Integer dureeEmpruntJours) {
        this.dureeEmpruntJours = dureeEmpruntJours;
    }
    
    public Integer getNombreProlongationsMax() {
        return nombreProlongationsMax;
    }
    
    public void setNombreProlongationsMax(Integer nombreProlongationsMax) {
        this.nombreProlongationsMax = nombreProlongationsMax;
    }
    
    public Integer getDureeProlongationJours() {
        return dureeProlongationJours;
    }
    
    public void setDureeProlongationJours(Integer dureeProlongationJours) {
        this.dureeProlongationJours = dureeProlongationJours;
    }
    
    public BigDecimal getAmendeParJour() {
        return amendeParJour;
    }
    
    public void setAmendeParJour(BigDecimal amendeParJour) {
        this.amendeParJour = amendeParJour;
    }
    
    public Integer getQuotaMaximum() {
        return quotaMaximum;
    }
    
    public void setQuotaMaximum(Integer quotaMaximum) {
        this.quotaMaximum = quotaMaximum;
    }
} 