package com.example.Biblio2.repository;

import com.example.Biblio2.model.RegleAdherent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegleAdherentRepository extends JpaRepository<RegleAdherent, Long> {
    
    Optional<RegleAdherent> findByTypeAdherent(String typeAdherent);
    
    boolean existsByTypeAdherent(String typeAdherent);
} 