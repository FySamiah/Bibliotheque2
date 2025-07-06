package com.example.Biblio2.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "prets")
public class Pret {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "adherent_id", nullable = false)
    private Adherent adherent;
    
    @ManyToOne
    @JoinColumn(name = "exemplaire_id", nullable = false)
    private Exemplaire exemplaire;
    
    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;
    
    @Column(name = "date_fin_prevue", nullable = false)
    private LocalDate dateFinPrevue;
    
    @Column(name = "date_retour_effective")
    private LocalDate dateRetourEffective;
    
    @Column(name = "type_pret", nullable = false)
    private String typePret; // domicile, sur_lieu
    
    @Column(name = "statut", nullable = false)
    private String statut; // en_cours, retourne, en_retard
    
    @Column(name = "nombre_prolongations")
    private Integer nombreProlongations = 0;
    
    @Column(name = "amende")
    private Double amende = 0.0;
    
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    
    @Column(name = "notes")
    private String notes;
    
    // Constructeurs
    public Pret() {}
    
    public Pret(Adherent adherent, Exemplaire exemplaire, LocalDate dateDebut, LocalDate dateFinPrevue, String typePret) {
        this.adherent = adherent;
        this.exemplaire = exemplaire;
        this.dateDebut = dateDebut;
        this.dateFinPrevue = dateFinPrevue;
        this.typePret = typePret;
        this.statut = "en_cours";
        this.nombreProlongations = 0;
        this.amende = 0.0;
        this.dateCreation = LocalDateTime.now();
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Adherent getAdherent() {
        return adherent;
    }
    
    public void setAdherent(Adherent adherent) {
        this.adherent = adherent;
    }
    
    public Exemplaire getExemplaire() {
        return exemplaire;
    }
    
    public void setExemplaire(Exemplaire exemplaire) {
        this.exemplaire = exemplaire;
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
    
    public LocalDate getDateRetourEffective() {
        return dateRetourEffective;
    }
    
    public void setDateRetourEffective(LocalDate dateRetourEffective) {
        this.dateRetourEffective = dateRetourEffective;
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
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
} 