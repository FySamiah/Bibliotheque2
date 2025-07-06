package com.example.Biblio2.controller;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.service.RegleAdherentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/adherents")
@CrossOrigin(origins = "*")
public class AdherentRestController {
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    @Autowired
    private RegleAdherentService regleAdherentService;
    
    // Récupérer les informations de l'adhérent connecté
    @GetMapping("/mes-informations")
    public ResponseEntity<AdherentDTO> getMesInformations(HttpSession session) {
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return ResponseEntity.status(401).build();
        }
        
        Optional<Adherent> adherent = adherentRepository.findByNumeroAdherent(nomUtilisateur);
        if (adherent.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Adherent a = adherent.get();
        AdherentDTO dto = new AdherentDTO();
        dto.setId(a.getId());
        dto.setNumeroAdherent(a.getNumeroAdherent());
        dto.setNom(a.getNom());
        dto.setPrenom(a.getPrenom());
        dto.setTypeAdherent(a.getTypeAdherent());
        dto.setAdresse(a.getAdresse());
        dto.setTelephone(a.getTelephone());
        dto.setStatut(a.getStatut());
        dto.setDateInscription(a.getDateInscription());
        dto.setQuotaActuel(a.getQuotaActuel());
        dto.setQuotaMaximum(a.getQuotaMaximum());
        
        return ResponseEntity.ok(dto);
    }
    
    // Récupérer les règles par type d'adhérent
    @GetMapping("/regles/{type}")
    public ResponseEntity<RegleAdherentDTO> getReglesByType(@PathVariable String type) {
        try {
            RegleAdherentDTO regles = regleAdherentService.getReglesByType(type);
            return ResponseEntity.ok(regles);
        } catch (Exception e) {
            // Retourner des valeurs par défaut si le service n'est pas disponible
            RegleAdherentDTO defaultRegle = new RegleAdherentDTO();
            defaultRegle.setTypeAdherent(type);
            defaultRegle.setDureeEmpruntJours(21);
            defaultRegle.setNombreProlongationsMax(2);
            defaultRegle.setDureeProlongationJours(7);
            defaultRegle.setAmendeParJour(new java.math.BigDecimal("0.50"));
            defaultRegle.setQuotaMaximum(5);
            return ResponseEntity.ok(defaultRegle);
        }
    }
    
    // Récupérer tous les adhérents
    @GetMapping
    public ResponseEntity<List<AdherentDTO>> getAllAdherents() {
        try {
            List<AdherentDTO> adherents = adherentRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
            return ResponseEntity.ok(adherents);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Méthode utilitaire pour convertir Adherent en AdherentDTO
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
        dto.setQuotaActuel(adherent.getQuotaActuel());
        dto.setQuotaMaximum(adherent.getQuotaMaximum());
        return dto;
    }
} 