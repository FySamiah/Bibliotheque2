package com.example.Biblio2.repository;

import com.example.Biblio2.model.Adherent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdherentRepository extends JpaRepository<Adherent, Long> {
    
    Optional<Adherent> findByUtilisateurId(Long utilisateurId);
    
    Optional<Adherent> findByNumeroAdherent(String numeroAdherent);
    
    @Query("SELECT a FROM Adherent a WHERE a.utilisateur.id = :utilisateurId")
    Optional<Adherent> findByUtilisateurIdQuery(@Param("utilisateurId") Long utilisateurId);
    
    List<Adherent> findByStatut(String statut);
    
    List<Adherent> findByTypeAdherent(String typeAdherent);
} 