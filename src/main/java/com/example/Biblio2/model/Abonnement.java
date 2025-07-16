package com.example.Biblio2.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "abonnements")
public class Abonnement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "adherent_id")
    private String adherentId;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "validite_abonnement")
    private String validiteAbonnement;

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAdherentId() { return adherentId; }
    public void setAdherentId(String adherentId) { this.adherentId = adherentId; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public String getValiditeAbonnement() { return validiteAbonnement; }
    public void setValiditeAbonnement(String validiteAbonnement) { this.validiteAbonnement = validiteAbonnement; }
} 