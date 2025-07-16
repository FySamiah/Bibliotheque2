package com.example.Biblio2.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "penalite_historique")
public class PenaliteHistorique {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "adherent_id")
    private String adherentId;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "pret_id")
    private Long pretId;

    @Column(name = "statut")
    private String statut; // active, terminee

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAdherentId() { return adherentId; }
    public void setAdherentId(String adherentId) { this.adherentId = adherentId; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public Long getPretId() { return pretId; }
    public void setPretId(Long pretId) { this.pretId = pretId; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
} 