package com.example.Biblio2.controller;

import com.example.Biblio2.dto.LoginRequest;
import com.example.Biblio2.dto.LoginResponse;
import com.example.Biblio2.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest, HttpSession session) {
        try {
            LoginResponse response = authService.authenticate(loginRequest);
            
            // Si la connexion réussit, stocker les informations en session
            if (response.isSuccess()) {
                session.setAttribute("nomUtilisateur", loginRequest.getNom());
                session.setAttribute("typeUtilisateur", response.getTypeUtilisateur());
                session.setAttribute("nomComplet", response.getNom() + " " + response.getPrenom());
                session.setAttribute("identifiant", response.getIdentifiant());
                session.setAttribute("userRole", response.getTypeUtilisateur().equals("BIBLIOTHECAIRE") ? "ADMIN" : "USER");
            }
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new LoginResponse(false, "Erreur lors de l'authentification: " + e.getMessage()));
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("API d'authentification fonctionnelle");
    }
    
    @GetMapping("/check-session")
    public ResponseEntity<String> checkSession(HttpSession session) {
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        String userRole = (String) session.getAttribute("userRole");
        
        if (nomUtilisateur != null && "ADMIN".equals(userRole)) {
            return ResponseEntity.ok("Session valide");
        } else {
            return ResponseEntity.status(401).body("Session invalide");
        }
    }
} 