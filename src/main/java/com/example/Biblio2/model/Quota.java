package com.example.Biblio2.model;

import jakarta.persistence.*;

@Entity
@Table(name = "quota")
public class Quota {
    @Id
    @Column(name = "adherent_id")
    private String adherentId;
    private int livresEmpruntes;
    private int joursPret;
    private int reservationLivres;
    private int prolongementPret;
    // Getters et setters
    public String getAdherentId() { return adherentId; }
    public void setAdherentId(String adherentId) { this.adherentId = adherentId; }
    public int getLivresEmpruntes() { return livresEmpruntes; }
    public void setLivresEmpruntes(int livresEmpruntes) { this.livresEmpruntes = livresEmpruntes; }
    public int getJoursPret() { return joursPret; }
    public void setJoursPret(int joursPret) { this.joursPret = joursPret; }
    public int getReservationLivres() { return reservationLivres; }
    public void setReservationLivres(int reservationLivres) { this.reservationLivres = reservationLivres; }
    public int getProlongementPret() { return prolongementPret; }
    public void setProlongementPret(int prolongementPret) { this.prolongementPret = prolongementPret; }
} 