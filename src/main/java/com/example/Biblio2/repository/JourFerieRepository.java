package com.example.Biblio2.repository;

import com.example.Biblio2.model.JourFerie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JourFerieRepository extends JpaRepository<JourFerie, java.time.LocalDate> {
} 