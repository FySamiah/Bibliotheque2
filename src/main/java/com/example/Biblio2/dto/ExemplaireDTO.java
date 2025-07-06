package com.example.Biblio2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class ExemplaireDTO {
    
    private Long id;
    
    @NotNull(message = "Le livre est obligatoire")
    private Long livreId;
    
    @NotBlank(message = "Le numéro d'exemplaire est obligatoire")
    private String numeroExemplaire;
    
    @NotBlank(message = "Le code-barre est obligatoire")
    private String codeBarre;
    
    @Pattern(regexp = "^(disponible|emprunte|reserve|en_reparation|perdu|retire)$", 
             message = "Le statut doit être: disponible, emprunte, reserve, en_reparation, perdu, retire")
    private String statut;
    
    @Pattern(regexp = "^(Neuf|Bon|Moyen|Mauvais)$", 
             message = "L'état doit être: Neuf, Bon, Moyen, Mauvais")
    private String etat;
    
    private String localisation;
    private LocalDate dateAcquisition;
    private String notes;
    
    // Informations du livre (pour l'affichage)
    private String titreLivre;
    private String auteurLivre;
    private String isbnLivre;
    
    // Constructeurs
    public ExemplaireDTO() {}
    
    public ExemplaireDTO(Long livreId, String numeroExemplaire, String codeBarre) {
        this.livreId = livreId;
        this.numeroExemplaire = numeroExemplaire;
        this.codeBarre = codeBarre;
        this.statut = "disponible";
        this.etat = "Neuf";
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getLivreId() {
        return livreId;
    }
    
    public void setLivreId(Long livreId) {
        this.livreId = livreId;
    }
    
    public String getNumeroExemplaire() {
        return numeroExemplaire;
    }
    
    public void setNumeroExemplaire(String numeroExemplaire) {
        this.numeroExemplaire = numeroExemplaire;
    }
    
    public String getCodeBarre() {
        return codeBarre;
    }
    
    public void setCodeBarre(String codeBarre) {
        this.codeBarre = codeBarre;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public String getEtat() {
        return etat;
    }
    
    public void setEtat(String etat) {
        this.etat = etat;
    }
    
    public String getLocalisation() {
        return localisation;
    }
    
    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }
    
    public LocalDate getDateAcquisition() {
        return dateAcquisition;
    }
    
    public void setDateAcquisition(LocalDate dateAcquisition) {
        this.dateAcquisition = dateAcquisition;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public String getTitreLivre() {
        return titreLivre;
    }
    
    public void setTitreLivre(String titreLivre) {
        this.titreLivre = titreLivre;
    }
    
    public String getAuteurLivre() {
        return auteurLivre;
    }
    
    public void setAuteurLivre(String auteurLivre) {
        this.auteurLivre = auteurLivre;
    }
    
    public String getIsbnLivre() {
        return isbnLivre;
    }
    
    public void setIsbnLivre(String isbnLivre) {
        this.isbnLivre = isbnLivre;
    }
} 