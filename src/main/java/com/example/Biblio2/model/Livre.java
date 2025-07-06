package com.example.Biblio2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "livres")
public class Livre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Le titre est obligatoire")
    @Column(name = "titre", nullable = false)
    private String titre;
    
    @NotBlank(message = "L'auteur est obligatoire")
    @Column(name = "auteur", nullable = false)
    private String auteur;
    
    @NotBlank(message = "L'ISBN est obligatoire")
    @Column(name = "isbn", unique = true, nullable = false)
    private String isbn;
    
    @Min(value = 1, message = "L'année de publication doit être positive")
    @Max(value = 2025, message = "L'année de publication ne peut pas dépasser l'année en cours")
    @Column(name = "annee_publication")
    private Integer anneePublication;
    
    @Min(value = 0, message = "Le nombre d'exemplaires doit être positif ou zéro")
    @Column(name = "nombre_exemplaires")
    private Integer nombreExemplaires;
    
    @Min(value = 0, message = "L'âge minimum doit être positif ou zéro")
    @Column(name = "age_minimum")
    private Integer ageMinimum;
    
    @Column(name = "genre")
    private String genre;
    
    @Column(name = "editeur")
    private String editeur;
    
    @Column(name = "langue")
    private String langue;
    
    @Column(name = "date_ajout")
    private LocalDate dateAjout;
    
    @JsonManagedReference
    @OneToMany(mappedBy = "livre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Exemplaire> exemplaires;
    
    @JsonManagedReference
    @OneToOne(mappedBy = "livre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Description description;
    
    // Constructeurs
    public Livre() {
        this.dateAjout = LocalDate.now();
    }
    
    public Livre(String titre, String auteur, String isbn) {
        this();
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
    }
    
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
    
    public List<Exemplaire> getExemplaires() {
        return exemplaires;
    }
    
    public void setExemplaires(List<Exemplaire> exemplaires) {
        this.exemplaires = exemplaires;
    }
    
    public Description getDescription() {
        return description;
    }
    
    public void setDescription(Description description) {
        this.description = description;
    }
} 