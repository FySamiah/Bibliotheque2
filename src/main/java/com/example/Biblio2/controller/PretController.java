package com.example.Biblio2.controller;

import com.example.Biblio2.dto.PretDTO;
import com.example.Biblio2.model.Pret;
import com.example.Biblio2.service.PretService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/prets")
@CrossOrigin(origins = "*")
public class PretController {
    
    @Autowired
    private PretService pretService;
    
    // Récupérer tous les prêts
    @GetMapping
    public ResponseEntity<List<PretDTO>> getAllPrets() {
        List<PretDTO> prets = pretService.getAllPrets();
        return ResponseEntity.ok(prets);
    }
    
    // Récupérer les prêts d'un adhérent
    @GetMapping("/adherent/{adherentId}")
    public ResponseEntity<List<PretDTO>> getPretsByAdherent(@PathVariable Long adherentId) {
        List<PretDTO> prets = pretService.getPretsByAdherent(adherentId);
        return ResponseEntity.ok(prets);
    }
    
    // Récupérer les prêts en cours d'un adhérent
    @GetMapping("/adherent/{adherentId}/en-cours")
    public ResponseEntity<List<PretDTO>> getPretsEnCoursByAdherent(@PathVariable Long adherentId) {
        List<PretDTO> prets = pretService.getPretsEnCoursByAdherent(adherentId);
        return ResponseEntity.ok(prets);
    }
    
    // Récupérer un prêt par ID
    @GetMapping("/{id}")
    public ResponseEntity<PretDTO> getPretById(@PathVariable Long id) {
        Optional<PretDTO> pret = pretService.getPretById(id);
        return pret.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Récupérer les prêts en retard
    @GetMapping("/en-retard")
    public ResponseEntity<List<PretDTO>> getPretsEnRetard() {
        List<PretDTO> prets = pretService.getPretsEnRetard();
        return ResponseEntity.ok(prets);
    }
    
    // Créer un nouveau prêt
    @PostMapping
    public ResponseEntity<?> createPret(@Valid @RequestBody PretDTO pretDTO) {
        try {
            PretDTO createdDTO = pretService.createPret(pretDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Retourner un prêt
    @PutMapping("/{id}/retourner")
    public ResponseEntity<?> retournerPret(@PathVariable Long id) {
        try {
            Pret pret = pretService.retournerPret(id);
            PretDTO returnedDTO = pretService.getPretById(pret.getId()).orElse(null);
            return ResponseEntity.ok(returnedDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Prolonger un prêt
    @PutMapping("/{id}/prolonger")
    public ResponseEntity<?> prolongerPret(@PathVariable Long id) {
        try {
            Pret pret = pretService.prolongerPret(id);
            PretDTO prolongedDTO = pretService.getPretById(pret.getId()).orElse(null);
            return ResponseEntity.ok(prolongedDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
} 