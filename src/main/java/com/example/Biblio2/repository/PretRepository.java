package com.example.Biblio2.repository;

import com.example.Biblio2.model.Pret;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PretRepository extends JpaRepository<Pret, Long> {
    List<Pret> findByAdherentId(Long adherentId);
    List<Pret> findByStatut(String statut);
    long countByAdherent_NumeroAdherentAndStatut(String numeroAdherent, String statut);
} 