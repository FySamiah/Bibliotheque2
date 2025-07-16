package com.example.Biblio2.service;

import com.example.Biblio2.dto.LoginRequest;
import com.example.Biblio2.dto.LoginResponse;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.model.Bibliothecaire;
import com.example.Biblio2.model.Utilisateur;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.repository.BibliothecaireRepository;
import com.example.Biblio2.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    @Autowired
    private BibliothecaireRepository bibliothecaireRepository;
    
    @Autowired
    private PasswordService passwordService;
    
    public LoginResponse authenticate(LoginRequest loginRequest) {
        String nom = loginRequest.getNom();
        String motDePasse = loginRequest.getMotDePasse();

        // Authentification statique pour le développement
        if ("admin".equals(nom) && "admin".equals(motDePasse)) {
            return new LoginResponse(
                true,
                "Connexion réussie - Bibliothécaire",
                "BIBLIOTHECAIRE",
                "Admin",
                "Test",
                "admin"
            );
        }

        // Accès statique pour un adhérent de test
        if ("adherent".equals(nom) && "adherent".equals(motDePasse)) {
            return new LoginResponse(
                true,
                "Connexion réussie - Adhérent",
                "ADHERENT",
                "Adhérent",
                "Test",
                "adherent1"
            );
        }

        return new LoginResponse(false, "Nom d'utilisateur ou mot de passe incorrect");
    }
    
    public boolean isBibliothecaire(Long utilisateurId) {
        return bibliothecaireRepository.findByUtilisateurId(utilisateurId).isPresent();
    }
    
    public boolean isAdherent(Long utilisateurId) {
        return adherentRepository.findByUtilisateurId(utilisateurId).isPresent();
    }
} 