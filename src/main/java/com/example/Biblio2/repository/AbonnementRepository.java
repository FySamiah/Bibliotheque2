package com.example.Biblio2.repository;

import com.example.Biblio2.model.Abonnement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;

public interface AbonnementRepository extends JpaRepository<Abonnement, Long> {
    boolean existsByAdherentIdAndDateFinGreaterThanEqualAndValiditeAbonnement(String adherentId, LocalDate date, String validiteAbonnement);
} 