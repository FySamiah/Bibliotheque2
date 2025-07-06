package com.example.Biblio2.repository;

import com.example.Biblio2.model.Bibliothecaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BibliothecaireRepository extends JpaRepository<Bibliothecaire, Long> {
    
    Optional<Bibliothecaire> findByMatricule(String matricule);
} 