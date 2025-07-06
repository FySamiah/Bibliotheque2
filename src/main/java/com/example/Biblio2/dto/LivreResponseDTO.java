package com.example.Biblio2.dto;

import java.time.LocalDate;

public class LivreResponseDTO {
    
    private Long id;
    private String titre;
    private String auteur;
    private String isbn;
    private Integer anneePublication;
    private Integer nombreExemplaires;
    private Integer ageMinimum;
    private String genre;
    private String editeur;
    private String langue;
    private LocalDate dateAjout;
    
    // Informations de description
    private String resume;
    private String motsCles;
    private Integer nombrePages;
    private String format;
    private Double prix;
    private String disponibilite;
    private String notes;
    
    // Constructeurs
    public LivreResponseDTO() {}
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitre() {
        return titre;
    }
    
    public void setTitre(String titre) {
        this.titre = titre;
    }
    
    public String getAuteur() {
        return auteur;
    }
    
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public Integer getAnneePublication() {
        return anneePublication;
    }
    
    public void setAnneePublication(Integer anneePublication) {
        this.anneePublication = anneePublication;
    }
    
    public Integer getNombreExemplaires() {
        return nombreExemplaires;
    }
    
    public void setNombreExemplaires(Integer nombreExemplaires) {
        this.nombreExemplaires = nombreExemplaires;
    }
    
    public Integer getAgeMinimum() {
        return ageMinimum;
    }
    
    public void setAgeMinimum(Integer ageMinimum) {
        this.ageMinimum = ageMinimum;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public String getEditeur() {
        return editeur;
    }
    
    public void setEditeur(String editeur) {
        this.editeur = editeur;
    }
    
    public String getLangue() {
        return langue;
    }
    
    public void setLangue(String langue) {
        this.langue = langue;
    }
    
    public LocalDate getDateAjout() {
        return dateAjout;
    }
    
    public void setDateAjout(LocalDate dateAjout) {
        this.dateAjout = dateAjout;
    }
    
    public String getResume() {
        return resume;
    }
    
    public void setResume(String resume) {
        this.resume = resume;
    }
    
    public String getMotsCles() {
        return motsCles;
    }
    
    public void setMotsCles(String motsCles) {
        this.motsCles = motsCles;
    }
    
    public Integer getNombrePages() {
        return nombrePages;
    }
    
    public void setNombrePages(Integer nombrePages) {
        this.nombrePages = nombrePages;
    }
    
    public String getFormat() {
        return format;
    }
    
    public void setFormat(String format) {
        this.format = format;
    }
    
    public Double getPrix() {
        return prix;
    }
    
    public void setPrix(Double prix) {
        this.prix = prix;
    }
    
    public String getDisponibilite() {
        return disponibilite;
    }
    
    public void setDisponibilite(String disponibilite) {
        this.disponibilite = disponibilite;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
} 