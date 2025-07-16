package com.example.Biblio2.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservation_statut")
public class ReservationStatut {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @Column(name = "statut", nullable = false)
    private String statut; // en_attente, validee, annulee, expiree

    @Column(name = "date_statut", nullable = false)
    private LocalDateTime dateStatut = LocalDateTime.now();

    @Column(name = "motif")
    private String motif;

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Reservation getReservation() { return reservation; }
    public void setReservation(Reservation reservation) { this.reservation = reservation; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public LocalDateTime getDateStatut() { return dateStatut; }
    public void setDateStatut(LocalDateTime dateStatut) { this.dateStatut = dateStatut; }
    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }
} 