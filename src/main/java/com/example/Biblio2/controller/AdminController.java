package com.example.Biblio2.controller;

import com.example.Biblio2.service.DataInitializationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    
    @Autowired
    private DataInitializationService dataInitializationService;
    
    @GetMapping("/init")
    public ResponseEntity<String> initializeData() {
        try {
            // Forcer l'initialisation des données
            dataInitializationService.initializeData();
            return ResponseEntity.ok("Données initialisées avec succès!");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body("Erreur lors de l'initialisation: " + e.getMessage());
        }
    }
    
    @GetMapping("/reset")
    public ResponseEntity<String> resetData() {
        try {
            // Supprimer toutes les données et réinitialiser
            dataInitializationService.initializeData();
            return ResponseEntity.ok("Données réinitialisées avec succès!");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body("Erreur lors de la réinitialisation: " + e.getMessage());
        }
    }
} 