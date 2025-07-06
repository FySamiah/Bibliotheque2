package com.example.Biblio2.repository;

import com.example.Biblio2.model.Exemplaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExemplaireRepository extends JpaRepository<Exemplaire, Long> {
    
    List<Exemplaire> findByLivreId(Long livreId);
    
    Optional<Exemplaire> findByNumeroExemplaire(String numeroExemplaire);
    
    List<Exemplaire> findByLivreIdAndStatut(Long livreId, String statut);
    
    List<Exemplaire> findByStatut(String statut);
    
    Optional<Exemplaire> findByCodeBarre(String codeBarre);
    
    boolean existsByCodeBarre(String codeBarre);
    
    boolean existsByNumeroExemplaire(String numeroExemplaire);
} 