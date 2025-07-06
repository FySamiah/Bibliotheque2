package com.example.Biblio2.controller;

import com.example.Biblio2.model.Utilisateur;
import com.example.Biblio2.repository.UtilisateurRepository;
import com.example.Biblio2.service.DataInitializationService;
import com.example.Biblio2.service.PasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    
    @Autowired
    private DataInitializationService dataInitializationService;
    
    @Autowired
    private PasswordService passwordService;
    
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
            utilisateurRepository.deleteAll();
            dataInitializationService.initializeData();
            return ResponseEntity.ok("Données réinitialisées avec succès!");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body("Erreur lors de la réinitialisation: " + e.getMessage());
        }
    }
    
    @GetMapping("/users")
    public ResponseEntity<List<Utilisateur>> getAllUsers() {
        List<Utilisateur> users = utilisateurRepository.findAll();
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/count")
    public ResponseEntity<String> getUserCount() {
        long count = utilisateurRepository.count();
        return ResponseEntity.ok("Nombre d'utilisateurs: " + count);
    }
    
    @GetMapping("/fix-passwords")
    public ResponseEntity<String> fixPasswords() {
        try {
            // Mettre à jour les mots de passe pour qu'ils correspondent à "password"
            String hashedPassword = passwordService.hashPassword("password");
            
            // Mettre à jour admin
            Utilisateur admin = utilisateurRepository.findByNom("admin").orElse(null);
            if (admin != null) {
                admin.setMotDePasse(hashedPassword);
                utilisateurRepository.save(admin);
            }
            
            // Mettre à jour adherent1
            Utilisateur adherent1 = utilisateurRepository.findByNom("adherent1").orElse(null);
            if (adherent1 != null) {
                adherent1.setMotDePasse(hashedPassword);
                utilisateurRepository.save(adherent1);
            }
            
            // Mettre à jour adherent2
            Utilisateur adherent2 = utilisateurRepository.findByNom("adherent2").orElse(null);
            if (adherent2 != null) {
                adherent2.setMotDePasse(hashedPassword);
                utilisateurRepository.save(adherent2);
            }
            
            return ResponseEntity.ok("Mots de passe corrigés avec succès!");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body("Erreur lors de la correction des mots de passe: " + e.getMessage());
        }
    }
} 