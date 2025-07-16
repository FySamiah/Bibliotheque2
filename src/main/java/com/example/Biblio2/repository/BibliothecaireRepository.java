package com.example.Biblio2.repository;

import com.example.Biblio2.model.Bibliothecaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BibliothecaireRepository extends JpaRepository<Bibliothecaire, Long> {
    
    Optional<Bibliothecaire> findByUtilisateurId(Long utilisateurId);
    
    Optional<Bibliothecaire> findByMatricule(String matricule);
    
    Optional<Bibliothecaire> findByNom(String nom);
    
    @Query("SELECT b FROM Bibliothecaire b WHERE b.utilisateur.id = :utilisateurId")
    Optional<Bibliothecaire> findByUtilisateurIdQuery(@Param("utilisateurId") Long utilisateurId);
} 