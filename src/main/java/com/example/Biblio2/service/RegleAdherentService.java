package com.example.Biblio2.service;

import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.model.RegleAdherent;
import com.example.Biblio2.repository.RegleAdherentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class RegleAdherentService {
    
    @Autowired
    private RegleAdherentRepository regleAdherentRepository;
    
    // Récupérer les règles par type d'adhérent
    public RegleAdherentDTO getReglesByType(String typeAdherent) {
        RegleAdherent regle = regleAdherentRepository.findByTypeAdherent(typeAdherent)
                .orElseGet(() -> createDefaultRegles(typeAdherent));
        
        return convertToDTO(regle);
    }
    
    // Créer des règles par défaut si elles n'existent pas
    private RegleAdherent createDefaultRegles(String typeAdherent) {
        RegleAdherent regle = new RegleAdherent();
        regle.setTypeAdherent(typeAdherent);
        
        // Règles par défaut selon le type
        switch (typeAdherent) {
            case "etudiant":
                regle.setDureeEmpruntJours(21);
                regle.setNombreProlongationsMax(2);
                regle.setDureeProlongationJours(7);
                regle.setAmendeParJour(BigDecimal.valueOf(0.50));
                regle.setQuotaMaximum(5);
                break;
            case "professionnel":
                regle.setDureeEmpruntJours(30);
                regle.setNombreProlongationsMax(3);
                regle.setDureeProlongationJours(14);
                regle.setAmendeParJour(BigDecimal.valueOf(1.00));
                regle.setQuotaMaximum(10);
                break;
            case "anonyme":
            default:
                regle.setDureeEmpruntJours(14);
                regle.setNombreProlongationsMax(1);
                regle.setDureeProlongationJours(7);
                regle.setAmendeParJour(BigDecimal.valueOf(0.25));
                regle.setQuotaMaximum(3);
                break;
        }
        
        return regleAdherentRepository.save(regle);
    }
    
    // Convertir en DTO
    private RegleAdherentDTO convertToDTO(RegleAdherent regle) {
        RegleAdherentDTO dto = new RegleAdherentDTO();
        dto.setTypeAdherent(regle.getTypeAdherent());
        dto.setDureeEmpruntJours(regle.getDureeEmpruntJours());
        dto.setNombreProlongationsMax(regle.getNombreProlongationsMax());
        dto.setDureeProlongationJours(regle.getDureeProlongationJours());
        dto.setAmendeParJour(regle.getAmendeParJour());
        dto.setQuotaMaximum(regle.getQuotaMaximum());
        return dto;
    }
    
    // Sauvegarder ou mettre à jour les règles
    public RegleAdherentDTO saveRegles(RegleAdherentDTO regleDTO) {
        RegleAdherent regle = regleAdherentRepository.findByTypeAdherent(regleDTO.getTypeAdherent())
                .orElse(new RegleAdherent());
        
        regle.setTypeAdherent(regleDTO.getTypeAdherent());
        regle.setDureeEmpruntJours(regleDTO.getDureeEmpruntJours());
        regle.setNombreProlongationsMax(regleDTO.getNombreProlongationsMax());
        regle.setDureeProlongationJours(regleDTO.getDureeProlongationJours());
        regle.setAmendeParJour(regleDTO.getAmendeParJour());
        regle.setQuotaMaximum(regleDTO.getQuotaMaximum());
        
        regle = regleAdherentRepository.save(regle);
        return convertToDTO(regle);
    }
    
    // Récupérer toutes les règles
    public Map<String, RegleAdherentDTO> getAllRegles() {
        Map<String, RegleAdherentDTO> regles = new HashMap<>();
        
        String[] types = {"etudiant", "professionnel", "anonyme"};
        for (String type : types) {
            regles.put(type, getReglesByType(type));
        }
        
        return regles;
    }
} 