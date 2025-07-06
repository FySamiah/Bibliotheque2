package com.example.Biblio2.repository;

import com.example.Biblio2.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    
    Optional<Utilisateur> findByNom(String nom);
    
    @Query("SELECT u FROM Utilisateur u WHERE u.nom = :nom AND u.motDePasse = :motDePasse")
    Optional<Utilisateur> findByNomAndMotDePasse(@Param("nom") String nom, @Param("motDePasse") String motDePasse);
    
    boolean existsByNom(String nom);
} 