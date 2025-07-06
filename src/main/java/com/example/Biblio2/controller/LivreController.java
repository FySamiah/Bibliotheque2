package com.example.Biblio2.controller;

import com.example.Biblio2.dto.LivreDTO;
import com.example.Biblio2.dto.LivreResponseDTO;
import com.example.Biblio2.model.Livre;
import com.example.Biblio2.service.LivreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/livres")
@CrossOrigin(origins = "*")
public class LivreController {
    
    @Autowired
    private LivreService livreService;
    
    // Récupérer tous les livres
    @GetMapping
    public ResponseEntity<List<LivreResponseDTO>> getAllLivres() {
        List<LivreResponseDTO> livres = livreService.getAllLivres();
        return ResponseEntity.ok(livres);
    }
    
    // Récupérer un livre par ID
    @GetMapping("/{id}")
    public ResponseEntity<Livre> getLivreById(@PathVariable Long id) {
        Optional<Livre> livre = livreService.getLivreById(id);
        return livre.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Récupérer un livre par ISBN
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<Livre> getLivreByIsbn(@PathVariable String isbn) {
        Optional<Livre> livre = livreService.getLivreByIsbn(isbn);
        return livre.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Rechercher des livres par mot-clé
    @GetMapping("/search")
    public ResponseEntity<List<LivreResponseDTO>> searchLivres(@RequestParam String keyword) {
        List<LivreResponseDTO> livres = livreService.searchLivres(keyword);
        return ResponseEntity.ok(livres);
    }
    
    // Créer un nouveau livre
    @PostMapping
    public ResponseEntity<?> createLivre(@Valid @RequestBody LivreDTO livreDTO) {
        try {
            Livre livre = livreService.createLivre(livreDTO);
            return ResponseEntity.ok(livre);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }
    
    // Mettre à jour un livre
    @PutMapping("/{id}")
    public ResponseEntity<?> updateLivre(@PathVariable Long id, @Valid @RequestBody LivreDTO livreDTO) {
        try {
            Livre livre = livreService.updateLivre(id, livreDTO);
            return ResponseEntity.ok(livre);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }
    
    // Supprimer un livre
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLivre(@PathVariable Long id) {
        try {
            livreService.deleteLivre(id);
            return ResponseEntity.ok("Livre supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }
    
    // Récupérer les livres disponibles
    @GetMapping("/disponibles")
    public ResponseEntity<List<LivreResponseDTO>> getAvailableLivres() {
        List<LivreResponseDTO> livres = livreService.getAvailableLivres();
        return ResponseEntity.ok(livres);
    }
    
    // Récupérer les exemplaires d'un livre
    @GetMapping("/{id}/exemplaires")
    public ResponseEntity<?> getExemplairesByLivreId(@PathVariable Long id) {
        try {
            var exemplaires = livreService.getExemplairesByLivreId(id);
            return ResponseEntity.ok(exemplaires);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }
} 