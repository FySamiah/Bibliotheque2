package com.example.Biblio2.repository;

import com.example.Biblio2.model.RegleAdherent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegleAdherentRepository extends JpaRepository<RegleAdherent, Long> {
    
    Optional<RegleAdherent> findByTypeAdherent(String typeAdherent);
    
    List<RegleAdherent> findByActif(Boolean actif);
    
    @Query("SELECT r FROM RegleAdherent r WHERE r.typeAdherent = :typeAdherent AND r.actif = true")
    Optional<RegleAdherent> findActiveByTypeAdherent(@Param("typeAdherent") String typeAdherent);
    
    boolean existsByTypeAdherent(String typeAdherent);
} 