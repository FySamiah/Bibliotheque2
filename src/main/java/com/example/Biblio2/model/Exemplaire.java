package com.example.Biblio2.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;
import java.time.LocalDate;

@Entity
@Table(name = "exemplaires")
public class Exemplaire {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "livre_id", referencedColumnName = "id")
    private Livre livre;
    
    @Column(name = "numero_exemplaire", unique = true)
    private String numeroExemplaire;
    
    @Column(name = "etat")
    private String etat; // Neuf, Bon, Moyen, Mauvais
    
    @Column(name = "localisation")
    private String localisation; // Rayon, étagère, etc.
    
    @Column(name = "date_acquisition")
    private LocalDate dateAcquisition;
    
    @Column(name = "statut")
    private String statut; // disponible, emprunte, reserve, en_reparation, perdu, retire
    
    @Column(name = "code_barre", unique = true)
    private String codeBarre;
    
    @Column(name = "notes")
    private String notes;
    
    // Constructeurs
    public Exemplaire() {
        this.dateAcquisition = LocalDate.now();
        this.statut = "disponible";
    }
    
    public Exemplaire(Livre livre, String numeroExemplaire) {
        this();
        this.livre = livre;
        this.numeroExemplaire = numeroExemplaire;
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
    
    public String getNumeroExemplaire() {
        return numeroExemplaire;
    }
    
    public void setNumeroExemplaire(String numeroExemplaire) {
        this.numeroExemplaire = numeroExemplaire;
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
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public String getCodeBarre() {
        return codeBarre;
    }
    
    public void setCodeBarre(String codeBarre) {
        this.codeBarre = codeBarre;
    }
} 