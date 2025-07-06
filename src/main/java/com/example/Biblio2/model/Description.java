package com.example.Biblio2.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "descriptions")
public class Description {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @JsonBackReference
    @OneToOne
    @JoinColumn(name = "livre_id", referencedColumnName = "id")
    private Livre livre;
    
    @Column(name = "resume", columnDefinition = "TEXT")
    private String resume;
    
    @Column(name = "mots_cles")
    private String motsCles;
    
    @Column(name = "nombre_pages")
    private Integer nombrePages;
    
    @Column(name = "format")
    private String format; // Broché, Relié, etc.
    
    @Column(name = "prix")
    private Double prix;
    
    @Column(name = "disponibilite")
    private String disponibilite; // Disponible, Épuisé, etc.
    
    @Column(name = "notes")
    private String notes;
    
    // Constructeurs
    public Description() {}
    
    public Description(Livre livre) {
        this.livre = livre;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Livre getLivre() {
        return livre;
    }
    
    public void setLivre(Livre livre) {
        this.livre = livre;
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