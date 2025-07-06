package com.example.Biblio2.repository;

import com.example.Biblio2.model.Description;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DescriptionRepository extends JpaRepository<Description, Long> {
    
    Optional<Description> findByLivreId(Long livreId);
} 