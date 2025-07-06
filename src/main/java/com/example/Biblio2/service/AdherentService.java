package com.example.Biblio2.service;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.repository.AdherentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdherentService {
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    // Récupérer tous les adhérents
    public List<AdherentDTO> getAllAdherents() {
        List<Adherent> adherents = adherentRepository.findAll();
        return adherents.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer un adhérent par ID
    public Optional<Adherent> getAdherentById(Long id) {
        return adherentRepository.findById(id);
    }
    
    // Récupérer un adhérent par numéro
    public Optional<Adherent> getAdherentByNumero(String numero) {
        return adherentRepository.findByNumeroAdherent(numero);
    }
    
    // Créer un adhérent
    public Adherent createAdherent(AdherentDTO adherentDTO) {
        // Validation des données
        validateAdherentData(adherentDTO);
        
        Adherent adherent = new Adherent();
        adherent.setNumeroAdherent(adherentDTO.getNumeroAdherent());
        adherent.setNom(adherentDTO.getNom());
        adherent.setPrenom(adherentDTO.getPrenom());
        adherent.setTypeAdherent(adherentDTO.getTypeAdherent());
        adherent.setAdresse(adherentDTO.getAdresse());
        adherent.setTelephone(adherentDTO.getTelephone());
        adherent.setStatut("actif");
        
        return adherentRepository.save(adherent);
    }
    
    // Mettre à jour un adhérent
    public Adherent updateAdherent(Long id, AdherentDTO adherentDTO) {
        Optional<Adherent> existingAdherent = adherentRepository.findById(id);
        if (existingAdherent.isEmpty()) {
            throw new RuntimeException("Adhérent non trouvé");
        }
        
        Adherent adherent = existingAdherent.get();
        adherent.setNom(adherentDTO.getNom());
        adherent.setPrenom(adherentDTO.getPrenom());
        adherent.setTypeAdherent(adherentDTO.getTypeAdherent());
        adherent.setAdresse(adherentDTO.getAdresse());
        adherent.setTelephone(adherentDTO.getTelephone());
        
        return adherentRepository.save(adherent);
    }
    
    // Désactiver un adhérent
    public void desactiverAdherent(Long id) {
        Optional<Adherent> adherent = adherentRepository.findById(id);
        if (adherent.isPresent()) {
            Adherent a = adherent.get();
            a.setStatut("inactif");
            adherentRepository.save(a);
        }
    }
    
    // Validation des données
    private void validateAdherentData(AdherentDTO adherentDTO) {
        if (adherentDTO.getNumeroAdherent() == null || adherentDTO.getNumeroAdherent().trim().isEmpty()) {
            throw new RuntimeException("Le numéro d'adhérent est obligatoire");
        }
        
        if (adherentDTO.getNom() == null || adherentDTO.getNom().trim().isEmpty()) {
            throw new RuntimeException("Le nom est obligatoire");
        }
        
        if (adherentDTO.getPrenom() == null || adherentDTO.getPrenom().trim().isEmpty()) {
            throw new RuntimeException("Le prénom est obligatoire");
        }
        
        if (adherentDTO.getTypeAdherent() != null && 
            !adherentDTO.getTypeAdherent().matches("etudiant|professionnel|anonyme")) {
            throw new RuntimeException("Le type d'adhérent doit être 'etudiant', 'professionnel' ou 'anonyme'");
        }
    }
    
    // Convertir en DTO
    private AdherentDTO convertToDTO(Adherent adherent) {
        AdherentDTO dto = new AdherentDTO();
        dto.setId(adherent.getId());
        dto.setNumeroAdherent(adherent.getNumeroAdherent());
        dto.setNom(adherent.getNom());
        dto.setPrenom(adherent.getPrenom());
        dto.setTypeAdherent(adherent.getTypeAdherent());
        dto.setAdresse(adherent.getAdresse());
        dto.setTelephone(adherent.getTelephone());
        dto.setStatut(adherent.getStatut());
        dto.setDateInscription(adherent.getDateInscription());
        return dto;
    }
} 