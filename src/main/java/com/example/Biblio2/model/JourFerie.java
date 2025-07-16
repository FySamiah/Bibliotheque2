package com.example.Biblio2.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "jours_feries")
public class JourFerie {
    @Id
    @Column(name = "date_ferie")
    private LocalDate dateFerie;

    public LocalDate getDateFerie() { return dateFerie; }
    public void setDateFerie(LocalDate dateFerie) { this.dateFerie = dateFerie; }
} 