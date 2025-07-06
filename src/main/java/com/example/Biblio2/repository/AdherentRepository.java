package com.example.Biblio2.repository;

import com.example.Biblio2.model.Adherent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdherentRepository extends JpaRepository<Adherent, Long> {
    
    Optional<Adherent> findByNumeroAdherent(String numeroAdherent);
    
    boolean existsByNumeroAdherent(String numeroAdherent);
} 