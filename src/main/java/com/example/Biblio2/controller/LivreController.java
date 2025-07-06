package com.example.Biblio2.controller;

import com.example.Biblio2.dto.LivreDTO;
import com.example.Biblio2.dto.LivreResponseDTO;
import com.example.Biblio2.model.Livre;
import com.example.Biblio2.service.LivreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
    
    // Récupérer tous les livres avec pagination et filtres
    @GetMapping
    public ResponseEntity<Page<LivreResponseDTO>> getAllLivres(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String disponibilite) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<LivreResponseDTO> livres = livreService.getLivresWithFilters(pageable, search, genre, disponibilite);
        return ResponseEntity.ok(livres);
    }
    
    // Récupérer tous les livres (sans pagination - pour compatibilité)
    @GetMapping("/all")
    public ResponseEntity<List<LivreResponseDTO>> getAllLivresSimple() {
        List<LivreResponseDTO> livres = livreService.getAllLivres();
        return ResponseEntity.ok(livres);
    }
    
    // Récupérer un livre par ID
    @GetMapping("/{id}")
    public ResponseEntity<Livre> getLivreById(@PathVariable Long id) {
        Optional<Livre> livreOpt = livreService.getLivreById(id);
        if (livreOpt.isPresent()) {
            return ResponseEntity.ok(livreOpt.get());
        } else {
            return ResponseEntity.notFound().build();
        }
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
    
    // Initialiser les données de test
    @PostMapping("/init")
    public ResponseEntity<?> initializeTestData() {
        try {
            livreService.initializeTestData();
            return ResponseEntity.ok("Données de test initialisées avec succès");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de l'initialisation: " + e.getMessage());
        }
    }
} 