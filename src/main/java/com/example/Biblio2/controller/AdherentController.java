package com.example.Biblio2.controller;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.service.AdherentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/adherents")
@CrossOrigin(origins = "*")
public class AdherentController {
    
    @Autowired
    private AdherentService adherentService;
    
    // Récupérer tous les adhérents
    @GetMapping
    public ResponseEntity<List<AdherentDTO>> getAllAdherents() {
        List<AdherentDTO> adherents = adherentService.getAllAdherents();
        return ResponseEntity.ok(adherents);
    }
    
    // Récupérer un adhérent par ID
    @GetMapping("/{id}")
    public ResponseEntity<AdherentDTO> getAdherentById(@PathVariable Long id) {
        Optional<AdherentDTO> adherent = adherentService.getAdherentById(id);
        return adherent.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Récupérer les adhérents par statut
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<AdherentDTO>> getAdherentsByStatut(@PathVariable String statut) {
        List<AdherentDTO> adherents = adherentService.getAdherentsByStatut(statut);
        return ResponseEntity.ok(adherents);
    }
    
    // Récupérer les adhérents par type
    @GetMapping("/type/{type}")
    public ResponseEntity<List<AdherentDTO>> getAdherentsByType(@PathVariable String type) {
        List<AdherentDTO> adherents = adherentService.getAdherentsByType(type);
        return ResponseEntity.ok(adherents);
    }
    
    // Créer un nouvel adhérent
    @PostMapping
    public ResponseEntity<?> createAdherent(@Valid @RequestBody AdherentDTO adherentDTO) {
        try {
            Adherent adherent = adherentService.createAdherent(adherentDTO);
            AdherentDTO createdDTO = adherentService.getAdherentById(adherent.getId()).orElse(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Mettre à jour un adhérent
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAdherent(@PathVariable Long id, @Valid @RequestBody AdherentDTO adherentDTO) {
        try {
            Adherent adherent = adherentService.updateAdherent(id, adherentDTO);
            AdherentDTO updatedDTO = adherentService.getAdherentById(adherent.getId()).orElse(null);
            return ResponseEntity.ok(updatedDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Désactiver un adhérent
    @PutMapping("/{id}/desactiver")
    public ResponseEntity<?> desactiverAdherent(@PathVariable Long id) {
        try {
            adherentService.desactiverAdherent(id);
            return ResponseEntity.ok("Adhérent désactivé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Réactiver un adhérent
    @PutMapping("/{id}/reactiver")
    public ResponseEntity<?> reactiverAdherent(@PathVariable Long id) {
        try {
            adherentService.reactiverAdherent(id);
            return ResponseEntity.ok("Adhérent réactivé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Supprimer un adhérent
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAdherent(@PathVariable Long id) {
        try {
            adherentService.deleteAdherent(id);
            return ResponseEntity.ok("Adhérent supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
} 