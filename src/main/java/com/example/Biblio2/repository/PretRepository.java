package com.example.Biblio2.repository;

import com.example.Biblio2.model.Pret;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PretRepository extends JpaRepository<Pret, Long> {
    
    // Récupérer les prêts d'un adhérent
    List<Pret> findByAdherentId(Long adherentId);
    
    // Récupérer les prêts d'un adhérent par statut
    List<Pret> findByAdherentIdAndStatut(Long adherentId, String statut);
    
    // Récupérer les prêts en cours d'un adhérent
    List<Pret> findByAdherentIdAndStatutIn(Long adherentId, List<String> statuts);
    
    // Récupérer les prêts d'un exemplaire
    List<Pret> findByExemplaireId(Long exemplaireId);
    
    // Récupérer les prêts par statut
    List<Pret> findByStatut(String statut);
    
    // Récupérer les prêts en retard
    @Query("SELECT p FROM Pret p WHERE p.statut = 'en_cours' AND p.dateFinPrevue < :dateActuelle")
    List<Pret> findPretsEnRetard(@Param("dateActuelle") LocalDate dateActuelle);
    
    // Compter les prêts en cours d'un adhérent
    @Query("SELECT COUNT(p) FROM Pret p WHERE p.adherent.id = :adherentId AND p.statut = 'en_cours'")
    Long countPretsEnCoursByAdherent(@Param("adherentId") Long adherentId);
    
    // Vérifier si un exemplaire est disponible
    @Query("SELECT COUNT(p) FROM Pret p WHERE p.exemplaire.id = :exemplaireId AND p.statut = 'en_cours'")
    Long countPretsEnCoursByExemplaire(@Param("exemplaireId") Long exemplaireId);
    
    // Récupérer les prêts avec informations complètes
    @Query("SELECT p FROM Pret p JOIN FETCH p.adherent a JOIN FETCH p.exemplaire e JOIN FETCH e.livre l WHERE p.adherent.id = :adherentId")
    List<Pret> findPretsWithDetailsByAdherent(@Param("adherentId") Long adherentId);
    
    // Récupérer tous les prêts avec détails
    @Query("SELECT p FROM Pret p JOIN FETCH p.adherent a JOIN FETCH p.exemplaire e JOIN FETCH e.livre l")
    List<Pret> findAllWithDetails();
} 