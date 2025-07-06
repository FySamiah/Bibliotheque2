package com.example.Biblio2.dto;

import java.math.BigDecimal;

public class RegleAdherentDTO {
    private String typeAdherent;
    private Integer dureeEmpruntJours;
    private Integer nombreProlongationsMax;
    private Integer dureeProlongationJours;
    private BigDecimal amendeParJour;
    private Integer quotaMaximum;
    
    // Constructeurs
    public RegleAdherentDTO() {}
    
    public RegleAdherentDTO(String typeAdherent, Integer dureeEmpruntJours, Integer nombreProlongationsMax, 
                           Integer dureeProlongationJours, BigDecimal amendeParJour, Integer quotaMaximum) {
        this.typeAdherent = typeAdherent;
        this.dureeEmpruntJours = dureeEmpruntJours;
        this.nombreProlongationsMax = nombreProlongationsMax;
        this.dureeProlongationJours = dureeProlongationJours;
        this.amendeParJour = amendeParJour;
        this.quotaMaximum = quotaMaximum;
    }
    
    // Getters et Setters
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