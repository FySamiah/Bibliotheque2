package com.example.Biblio2.controller;

import com.example.Biblio2.dto.ExemplaireDTO;
import com.example.Biblio2.model.Exemplaire;
import com.example.Biblio2.service.ExemplaireService;
import com.example.Biblio2.service.LivreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/exemplaires")
@CrossOrigin(origins = "*")
public class ExemplaireController {
    
    @Autowired
    private ExemplaireService exemplaireService;
    
    @Autowired
    private LivreService livreService;
    
    // Récupérer tous les exemplaires
    @GetMapping
    public ResponseEntity<List<ExemplaireDTO>> getAllExemplaires() {
        List<ExemplaireDTO> exemplaires = exemplaireService.getAllExemplaires();
        return ResponseEntity.ok(exemplaires);
    }
    
    // Récupérer un exemplaire par ID
    @GetMapping("/{id}")
    public ResponseEntity<ExemplaireDTO> getExemplaireById(@PathVariable Long id) {
        Optional<ExemplaireDTO> exemplaire = exemplaireService.getExemplaireById(id);
        return exemplaire.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Récupérer les exemplaires d'un livre
    @GetMapping("/livre/{livreId}")
    public ResponseEntity<List<ExemplaireDTO>> getExemplairesByLivreId(@PathVariable Long livreId) {
        List<ExemplaireDTO> exemplaires = exemplaireService.getExemplairesByLivreId(livreId);
        return ResponseEntity.ok(exemplaires);
    }
    
    // Récupérer les exemplaires par statut
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<ExemplaireDTO>> getExemplairesByStatut(@PathVariable String statut) {
        List<ExemplaireDTO> exemplaires = exemplaireService.getExemplairesByStatut(statut);
        return ResponseEntity.ok(exemplaires);
    }
    
    // Créer un nouvel exemplaire
    @PostMapping
    public ResponseEntity<?> createExemplaire(@Valid @RequestBody ExemplaireDTO exemplaireDTO) {
        try {
            Exemplaire exemplaire = exemplaireService.createExemplaire(exemplaireDTO);
            ExemplaireDTO createdDTO = exemplaireService.getExemplaireById(exemplaire.getId()).orElse(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Mettre à jour un exemplaire
    @PutMapping("/{id}")
    public ResponseEntity<?> updateExemplaire(@PathVariable Long id, @Valid @RequestBody ExemplaireDTO exemplaireDTO) {
        try {
            Exemplaire exemplaire = exemplaireService.updateExemplaire(id, exemplaireDTO);
            ExemplaireDTO updatedDTO = exemplaireService.getExemplaireById(exemplaire.getId()).orElse(null);
            return ResponseEntity.ok(updatedDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Supprimer un exemplaire
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExemplaire(@PathVariable Long id) {
        try {
            exemplaireService.deleteExemplaire(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
} 