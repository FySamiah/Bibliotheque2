package com.example.Biblio2.service;

import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.model.RegleAdherent;
import com.example.Biblio2.repository.RegleAdherentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RegleAdherentService {
    
    @Autowired
    private RegleAdherentRepository regleAdherentRepository;
    
    // Récupérer toutes les règles
    public List<RegleAdherentDTO> getAllRegles() {
        List<RegleAdherent> regles = regleAdherentRepository.findAll();
        return regles.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer les règles actives
    public List<RegleAdherentDTO> getActiveRegles() {
        List<RegleAdherent> regles = regleAdherentRepository.findByActif(true);
        return regles.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer une règle par ID
    public Optional<RegleAdherentDTO> getRegleById(Long id) {
        Optional<RegleAdherent> regle = regleAdherentRepository.findById(id);
        return regle.map(this::convertToDTO);
    }
    
    // Récupérer une règle par type d'adhérent
    public Optional<RegleAdherentDTO> getRegleByType(String typeAdherent) {
        Optional<RegleAdherent> regle = regleAdherentRepository.findActiveByTypeAdherent(typeAdherent);
        return regle.map(this::convertToDTO);
    }
    
    // Créer une nouvelle règle
    public RegleAdherent createRegle(RegleAdherentDTO regleDTO) {
        // Vérifier si une règle existe déjà pour ce type
        if (regleAdherentRepository.existsByTypeAdherent(regleDTO.getTypeAdherent())) {
            throw new RuntimeException("Une règle existe déjà pour le type d'adhérent: " + regleDTO.getTypeAdherent());
        }
        
        RegleAdherent regle = new RegleAdherent();
        regle.setTypeAdherent(regleDTO.getTypeAdherent());
        regle.setQuotaMaximum(regleDTO.getQuotaMaximum());
        regle.setDureeEmpruntJours(regleDTO.getDureeEmpruntJours());
        regle.setDureeProlongationJours(regleDTO.getDureeProlongationJours());
        regle.setNombreProlongationsMax(regleDTO.getNombreProlongationsMax());
        regle.setAmendeParJourRetard(regleDTO.getAmendeParJourRetard());
        regle.setActif(regleDTO.getActif());
        
        return regleAdherentRepository.save(regle);
    }
    
    // Mettre à jour une règle
    public RegleAdherent updateRegle(Long id, RegleAdherentDTO regleDTO) {
        Optional<RegleAdherent> existingRegle = regleAdherentRepository.findById(id);
        if (existingRegle.isEmpty()) {
            throw new RuntimeException("Règle non trouvée");
        }
        
        RegleAdherent regle = existingRegle.get();
        
        // Vérifier si le type a changé et s'il existe déjà
        if (!regle.getTypeAdherent().equals(regleDTO.getTypeAdherent()) && 
            regleAdherentRepository.existsByTypeAdherent(regleDTO.getTypeAdherent())) {
            throw new RuntimeException("Une règle existe déjà pour le type d'adhérent: " + regleDTO.getTypeAdherent());
        }
        
        regle.setTypeAdherent(regleDTO.getTypeAdherent());
        regle.setQuotaMaximum(regleDTO.getQuotaMaximum());
        regle.setDureeEmpruntJours(regleDTO.getDureeEmpruntJours());
        regle.setDureeProlongationJours(regleDTO.getDureeProlongationJours());
        regle.setNombreProlongationsMax(regleDTO.getNombreProlongationsMax());
        regle.setAmendeParJourRetard(regleDTO.getAmendeParJourRetard());
        regle.setActif(regleDTO.getActif());
        
        return regleAdherentRepository.save(regle);
    }
    
    // Activer/désactiver une règle
    public void toggleRegleStatus(Long id) {
        Optional<RegleAdherent> regle = regleAdherentRepository.findById(id);
        if (regle.isEmpty()) {
            throw new RuntimeException("Règle non trouvée");
        }
        
        RegleAdherent r = regle.get();
        r.setActif(!r.getActif());
        regleAdherentRepository.save(r);
    }
    
    // Supprimer une règle
    public void deleteRegle(Long id) {
        Optional<RegleAdherent> regle = regleAdherentRepository.findById(id);
        if (regle.isEmpty()) {
            throw new RuntimeException("Règle non trouvée");
        }
        
        regleAdherentRepository.deleteById(id);
    }
    
    // Initialiser les règles par défaut
    public void initializeDefaultRegles() {
        // Règle pour les étudiants
        if (!regleAdherentRepository.existsByTypeAdherent("etudiant")) {
            RegleAdherentDTO etudiant = new RegleAdherentDTO("etudiant", 5, 21);
            etudiant.setDureeProlongationJours(7);
            etudiant.setNombreProlongationsMax(2);
            etudiant.setAmendeParJourRetard(0.25);
            createRegle(etudiant);
        }
        
        // Règle pour les professionnels
        if (!regleAdherentRepository.existsByTypeAdherent("professionnel")) {
            RegleAdherentDTO professionnel = new RegleAdherentDTO("professionnel", 8, 30);
            professionnel.setDureeProlongationJours(14);
            professionnel.setNombreProlongationsMax(3);
            professionnel.setAmendeParJourRetard(0.50);
            createRegle(professionnel);
        }
        
        // Règle pour les anonymes
        if (!regleAdherentRepository.existsByTypeAdherent("anonyme")) {
            RegleAdherentDTO anonyme = new RegleAdherentDTO("anonyme", 3, 14);
            anonyme.setDureeProlongationJours(7);
            anonyme.setNombreProlongationsMax(1);
            anonyme.setAmendeParJourRetard(0.75);
            createRegle(anonyme);
        }
    }
    
    // Convertir un RegleAdherent en RegleAdherentDTO
    private RegleAdherentDTO convertToDTO(RegleAdherent regle) {
        RegleAdherentDTO dto = new RegleAdherentDTO();
        dto.setId(regle.getId());
        dto.setTypeAdherent(regle.getTypeAdherent());
        dto.setQuotaMaximum(regle.getQuotaMaximum());
        dto.setDureeEmpruntJours(regle.getDureeEmpruntJours());
        dto.setDureeProlongationJours(regle.getDureeProlongationJours());
        dto.setNombreProlongationsMax(regle.getNombreProlongationsMax());
        dto.setAmendeParJourRetard(regle.getAmendeParJourRetard());
        dto.setActif(regle.getActif());
        
        return dto;
    }
} 