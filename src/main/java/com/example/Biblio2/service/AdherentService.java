package com.example.Biblio2.service;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.model.Utilisateur;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdherentService {
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    
    @Autowired
    private PasswordService passwordService;
    
    @Autowired
    private RegleAdherentService regleAdherentService;
    
    // Récupérer tous les adhérents
    public List<AdherentDTO> getAllAdherents() {
        List<Adherent> adherents = adherentRepository.findAll();
        return adherents.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer un adhérent par ID
    public Optional<AdherentDTO> getAdherentById(Long id) {
        Optional<Adherent> adherent = adherentRepository.findById(id);
        return adherent.map(this::convertToDTO);
    }
    
    // Récupérer les adhérents par statut
    public List<AdherentDTO> getAdherentsByStatut(String statut) {
        List<Adherent> adherents = adherentRepository.findByStatut(statut);
        return adherents.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer les adhérents par type
    public List<AdherentDTO> getAdherentsByType(String type) {
        List<Adherent> adherents = adherentRepository.findByTypeAdherent(type);
        return adherents.stream().map(this::convertToDTO).toList();
    }
    
    // Créer un nouvel adhérent
    public Adherent createAdherent(AdherentDTO adherentDTO) {
        // Vérifier si le login existe déjà
        if (utilisateurRepository.existsByNom(adherentDTO.getLogin())) {
            throw new RuntimeException("Un utilisateur avec ce login existe déjà");
        }
        
        // Créer l'utilisateur
        String hashedPassword = passwordService.hashPassword(adherentDTO.getMotDePasse());
        Utilisateur utilisateur = new Utilisateur(adherentDTO.getLogin(), hashedPassword, adherentDTO.getEmail());
        utilisateur = utilisateurRepository.save(utilisateur);
        
        // Générer le numéro d'adhérent
        String numeroAdherent = generateNumeroAdherent();
        
        // Récupérer les règles pour le type d'adhérent
        Optional<RegleAdherentDTO> regle = regleAdherentService.getRegleByType(adherentDTO.getTypeAdherent());
        
        // Créer l'adhérent
        Adherent adherent = new Adherent();
        adherent.setUtilisateur(utilisateur);
        adherent.setNumeroAdherent(numeroAdherent);
        adherent.setNom(adherentDTO.getNom());
        adherent.setPrenom(adherentDTO.getPrenom());
        adherent.setAdresse(adherentDTO.getAdresse());
        adherent.setTelephone(adherentDTO.getTelephone());
        adherent.setTypeAdherent(adherentDTO.getTypeAdherent());
        
        // Utiliser les règles par défaut si disponibles, sinon les valeurs du DTO
        if (regle.isPresent()) {
            adherent.setQuotaMaximum(regle.get().getQuotaMaximum());
        } else {
            adherent.setQuotaMaximum(adherentDTO.getQuotaMaximum() != null ? adherentDTO.getQuotaMaximum() : 3);
        }
        
        adherent.setQuotaActuel(0);
        adherent.setDateInscription(LocalDate.now());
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
        
        // Vérifier si le login a changé et s'il existe déjà
        if (!adherent.getUtilisateur().getNom().equals(adherentDTO.getLogin()) && 
            utilisateurRepository.existsByNom(adherentDTO.getLogin())) {
            throw new RuntimeException("Un utilisateur avec ce login existe déjà");
        }
        
        // Mettre à jour l'utilisateur
        Utilisateur utilisateur = adherent.getUtilisateur();
        utilisateur.setNom(adherentDTO.getLogin());
        if (adherentDTO.getMotDePasse() != null && !adherentDTO.getMotDePasse().isEmpty()) {
            String hashedPassword = passwordService.hashPassword(adherentDTO.getMotDePasse());
            utilisateur.setMotDePasse(hashedPassword);
        }
        utilisateur.setEmail(adherentDTO.getEmail());
        utilisateurRepository.save(utilisateur);
        
        // Mettre à jour l'adhérent
        adherent.setNom(adherentDTO.getNom());
        adherent.setPrenom(adherentDTO.getPrenom());
        adherent.setAdresse(adherentDTO.getAdresse());
        adherent.setTelephone(adherentDTO.getTelephone());
        adherent.setTypeAdherent(adherentDTO.getTypeAdherent());
        adherent.setQuotaMaximum(adherentDTO.getQuotaMaximum());
        adherent.setQuotaActuel(adherentDTO.getQuotaActuel());
        adherent.setStatut(adherentDTO.getStatut());
        
        return adherentRepository.save(adherent);
    }
    
    // Désactiver un adhérent
    public void desactiverAdherent(Long id) {
        Optional<Adherent> adherent = adherentRepository.findById(id);
        if (adherent.isEmpty()) {
            throw new RuntimeException("Adhérent non trouvé");
        }
        
        Adherent adh = adherent.get();
        adh.setStatut("inactif");
        adherentRepository.save(adh);
    }
    
    // Réactiver un adhérent
    public void reactiverAdherent(Long id) {
        Optional<Adherent> adherent = adherentRepository.findById(id);
        if (adherent.isEmpty()) {
            throw new RuntimeException("Adhérent non trouvé");
        }
        
        Adherent adh = adherent.get();
        adh.setStatut("actif");
        adherentRepository.save(adh);
    }
    
    // Supprimer un adhérent
    public void deleteAdherent(Long id) {
        Optional<Adherent> adherent = adherentRepository.findById(id);
        if (adherent.isEmpty()) {
            throw new RuntimeException("Adhérent non trouvé");
        }
        
        // Supprimer l'utilisateur associé
        Utilisateur utilisateur = adherent.get().getUtilisateur();
        adherentRepository.deleteById(id);
        utilisateurRepository.delete(utilisateur);
    }
    
    // Générer un numéro d'adhérent unique
    private String generateNumeroAdherent() {
        long count = adherentRepository.count();
        return String.format("ADH%06d", count + 1);
    }
    
    // Convertir un Adherent en AdherentDTO
    private AdherentDTO convertToDTO(Adherent adherent) {
        AdherentDTO dto = new AdherentDTO();
        dto.setId(adherent.getId());
        dto.setNom(adherent.getNom());
        dto.setPrenom(adherent.getPrenom());
        dto.setLogin(adherent.getUtilisateur().getNom());
        dto.setEmail(adherent.getUtilisateur().getEmail());
        dto.setAdresse(adherent.getAdresse());
        dto.setTelephone(adherent.getTelephone());
        dto.setTypeAdherent(adherent.getTypeAdherent());
        dto.setQuotaMaximum(adherent.getQuotaMaximum());
        dto.setQuotaActuel(adherent.getQuotaActuel());
        dto.setDateInscription(adherent.getDateInscription());
        dto.setStatut(adherent.getStatut());
        
        return dto;
    }
} 