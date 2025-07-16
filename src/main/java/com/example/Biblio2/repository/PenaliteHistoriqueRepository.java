package com.example.Biblio2.repository;

import com.example.Biblio2.model.PenaliteHistorique;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PenaliteHistoriqueRepository extends JpaRepository<PenaliteHistorique, Long> {
    List<PenaliteHistorique> findByAdherentIdAndStatut(String adherentId, String statut);
    boolean existsByAdherentIdAndStatut(String adherentId, String statut);
    List<PenaliteHistorique> findByAdherentId(String adherentId);
} 