package com.example.Biblio2.service;

import com.example.Biblio2.dto.ExemplaireDTO;
import com.example.Biblio2.model.Exemplaire;
import com.example.Biblio2.model.Livre;
import com.example.Biblio2.repository.ExemplaireRepository;
import com.example.Biblio2.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ExemplaireService {
    
    @Autowired
    private ExemplaireRepository exemplaireRepository;
    
    @Autowired
    private LivreRepository livreRepository;
    
    // Récupérer tous les exemplaires
    public List<ExemplaireDTO> getAllExemplaires() {
        List<Exemplaire> exemplaires = exemplaireRepository.findAll();
        return exemplaires.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer un exemplaire par ID
    public Optional<ExemplaireDTO> getExemplaireById(Long id) {
        Optional<Exemplaire> exemplaire = exemplaireRepository.findById(id);
        return exemplaire.map(this::convertToDTO);
    }
    
    // Récupérer les exemplaires d'un livre
    public List<ExemplaireDTO> getExemplairesByLivreId(Long livreId) {
        List<Exemplaire> exemplaires = exemplaireRepository.findByLivreId(livreId);
        return exemplaires.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer les exemplaires par statut
    public List<ExemplaireDTO> getExemplairesByStatut(String statut) {
        List<Exemplaire> exemplaires = exemplaireRepository.findByStatut(statut);
        return exemplaires.stream().map(this::convertToDTO).toList();
    }
    
    // Créer un nouvel exemplaire
    public Exemplaire createExemplaire(ExemplaireDTO exemplaireDTO) {
        // Vérifier si le livre existe
        Optional<Livre> livre = livreRepository.findById(exemplaireDTO.getLivreId());
        if (livre.isEmpty()) {
            throw new RuntimeException("Livre non trouvé");
        }
        
        // Vérifier si le code-barre existe déjà
        if (exemplaireRepository.existsByCodeBarre(exemplaireDTO.getCodeBarre())) {
            throw new RuntimeException("Un exemplaire avec ce code-barre existe déjà");
        }
        
        // Vérifier si le numéro d'exemplaire existe déjà
        if (exemplaireRepository.existsByNumeroExemplaire(exemplaireDTO.getNumeroExemplaire())) {
            throw new RuntimeException("Un exemplaire avec ce numéro existe déjà");
        }
        
        Exemplaire exemplaire = new Exemplaire();
        exemplaire.setLivre(livre.get());
        exemplaire.setNumeroExemplaire(exemplaireDTO.getNumeroExemplaire());
        exemplaire.setCodeBarre(exemplaireDTO.getCodeBarre());
        exemplaire.setStatut(exemplaireDTO.getStatut());
        exemplaire.setEtat(exemplaireDTO.getEtat());
        exemplaire.setLocalisation(exemplaireDTO.getLocalisation());
        exemplaire.setDateAcquisition(exemplaireDTO.getDateAcquisition() != null ? exemplaireDTO.getDateAcquisition() : LocalDate.now());
        exemplaire.setNotes(exemplaireDTO.getNotes());
        
        return exemplaireRepository.save(exemplaire);
    }
    
    // Mettre à jour un exemplaire
    public Exemplaire updateExemplaire(Long id, ExemplaireDTO exemplaireDTO) {
        Optional<Exemplaire> existingExemplaire = exemplaireRepository.findById(id);
        if (existingExemplaire.isEmpty()) {
            throw new RuntimeException("Exemplaire non trouvé");
        }
        
        Exemplaire exemplaire = existingExemplaire.get();
        
        // Vérifier si le livre existe
        Optional<Livre> livre = livreRepository.findById(exemplaireDTO.getLivreId());
        if (livre.isEmpty()) {
            throw new RuntimeException("Livre non trouvé");
        }
        
        // Vérifier si le code-barre a changé et s'il existe déjà
        if (!exemplaire.getCodeBarre().equals(exemplaireDTO.getCodeBarre()) && 
            exemplaireRepository.existsByCodeBarre(exemplaireDTO.getCodeBarre())) {
            throw new RuntimeException("Un exemplaire avec ce code-barre existe déjà");
        }
        
        // Vérifier si le numéro d'exemplaire a changé et s'il existe déjà
        if (!exemplaire.getNumeroExemplaire().equals(exemplaireDTO.getNumeroExemplaire()) && 
            exemplaireRepository.existsByNumeroExemplaire(exemplaireDTO.getNumeroExemplaire())) {
            throw new RuntimeException("Un exemplaire avec ce numéro existe déjà");
        }
        
        exemplaire.setLivre(livre.get());
        exemplaire.setNumeroExemplaire(exemplaireDTO.getNumeroExemplaire());
        exemplaire.setCodeBarre(exemplaireDTO.getCodeBarre());
        exemplaire.setStatut(exemplaireDTO.getStatut());
        exemplaire.setEtat(exemplaireDTO.getEtat());
        exemplaire.setLocalisation(exemplaireDTO.getLocalisation());
        exemplaire.setDateAcquisition(exemplaireDTO.getDateAcquisition());
        exemplaire.setNotes(exemplaireDTO.getNotes());
        
        return exemplaireRepository.save(exemplaire);
    }
    
    // Supprimer un exemplaire
    public void deleteExemplaire(Long id) {
        Optional<Exemplaire> exemplaire = exemplaireRepository.findById(id);
        if (exemplaire.isEmpty()) {
            throw new RuntimeException("Exemplaire non trouvé");
        }
        
        exemplaireRepository.deleteById(id);
    }
    
    // Convertir un Exemplaire en ExemplaireDTO
    private ExemplaireDTO convertToDTO(Exemplaire exemplaire) {
        ExemplaireDTO dto = new ExemplaireDTO();
        dto.setId(exemplaire.getId());
        dto.setLivreId(exemplaire.getLivre().getId());
        dto.setNumeroExemplaire(exemplaire.getNumeroExemplaire());
        dto.setCodeBarre(exemplaire.getCodeBarre());
        dto.setStatut(exemplaire.getStatut());
        dto.setEtat(exemplaire.getEtat());
        dto.setLocalisation(exemplaire.getLocalisation());
        dto.setDateAcquisition(exemplaire.getDateAcquisition());
        dto.setNotes(exemplaire.getNotes());
        
        // Ajouter les informations du livre
        Livre livre = exemplaire.getLivre();
        dto.setTitreLivre(livre.getTitre());
        dto.setAuteurLivre(livre.getAuteur());
        dto.setIsbnLivre(livre.getIsbn());
        
        return dto;
    }
} 