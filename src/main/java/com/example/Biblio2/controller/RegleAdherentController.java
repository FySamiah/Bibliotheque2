package com.example.Biblio2.controller;

import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.model.RegleAdherent;
import com.example.Biblio2.service.RegleAdherentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/regles-adherents")
@CrossOrigin(origins = "*")
public class RegleAdherentController {
    
    @Autowired
    private RegleAdherentService regleAdherentService;
    
    // Récupérer toutes les règles
    @GetMapping
    public ResponseEntity<List<RegleAdherentDTO>> getAllRegles() {
        List<RegleAdherentDTO> regles = regleAdherentService.getAllRegles();
        return ResponseEntity.ok(regles);
    }
    
    // Récupérer les règles actives
    @GetMapping("/actives")
    public ResponseEntity<List<RegleAdherentDTO>> getActiveRegles() {
        List<RegleAdherentDTO> regles = regleAdherentService.getActiveRegles();
        return ResponseEntity.ok(regles);
    }
    
    // Récupérer une règle par ID
    @GetMapping("/{id}")
    public ResponseEntity<RegleAdherentDTO> getRegleById(@PathVariable Long id) {
        Optional<RegleAdherentDTO> regle = regleAdherentService.getRegleById(id);
        return regle.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Récupérer une règle par type d'adhérent
    @GetMapping("/type/{type}")
    public ResponseEntity<RegleAdherentDTO> getRegleByType(@PathVariable String type) {
        Optional<RegleAdherentDTO> regle = regleAdherentService.getRegleByType(type);
        return regle.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Créer une nouvelle règle
    @PostMapping
    public ResponseEntity<?> createRegle(@Valid @RequestBody RegleAdherentDTO regleDTO) {
        try {
            RegleAdherent regle = regleAdherentService.createRegle(regleDTO);
            RegleAdherentDTO createdDTO = regleAdherentService.getRegleById(regle.getId()).orElse(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Mettre à jour une règle
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRegle(@PathVariable Long id, @Valid @RequestBody RegleAdherentDTO regleDTO) {
        try {
            RegleAdherent regle = regleAdherentService.updateRegle(id, regleDTO);
            RegleAdherentDTO updatedDTO = regleAdherentService.getRegleById(regle.getId()).orElse(null);
            return ResponseEntity.ok(updatedDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Activer/désactiver une règle
    @PutMapping("/{id}/toggle")
    public ResponseEntity<?> toggleRegleStatus(@PathVariable Long id) {
        try {
            regleAdherentService.toggleRegleStatus(id);
            return ResponseEntity.ok("Statut de la règle modifié avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Supprimer une règle
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRegle(@PathVariable Long id) {
        try {
            regleAdherentService.deleteRegle(id);
            return ResponseEntity.ok("Règle supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Initialiser les règles par défaut
    @PostMapping("/init")
    public ResponseEntity<?> initializeDefaultRegles() {
        try {
            regleAdherentService.initializeDefaultRegles();
            return ResponseEntity.ok("Règles par défaut initialisées avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
} 