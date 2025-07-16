package com.example.Biblio2.repository;

import com.example.Biblio2.model.Quota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuotaRepository extends JpaRepository<Quota, String> {
    Quota findByAdherentId(String adherentId);
} 