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
        
        // Vérifier si l'utilisateur existe
        Optional<Utilisateur> utilisateurOpt = utilisateurRepository.findByNom(nom);
        
        if (utilisateurOpt.isEmpty()) {
            return new LoginResponse(false, "Nom d'utilisateur ou mot de passe incorrect");
        }
        
        Utilisateur utilisateur = utilisateurOpt.get();
        
        // Vérifier le mot de passe
        if (!passwordService.matches(motDePasse, utilisateur.getMotDePasse())) {
            return new LoginResponse(false, "Nom d'utilisateur ou mot de passe incorrect");
        }
        
        // Vérifier si c'est un bibliothécaire
        Optional<Bibliothecaire> bibliothecaireOpt = bibliothecaireRepository.findByUtilisateurId(utilisateur.getId());
        if (bibliothecaireOpt.isPresent()) {
            Bibliothecaire bibliothecaire = bibliothecaireOpt.get();
            return new LoginResponse(
                true,
                "Connexion réussie - Bibliothécaire",
                "BIBLIOTHECAIRE",
                bibliothecaire.getNom(),
                bibliothecaire.getPrenom(),
                bibliothecaire.getMatricule()
            );
        }
        
        // Vérifier si c'est un adhérent
        Optional<Adherent> adherentOpt = adherentRepository.findByUtilisateurId(utilisateur.getId());
        if (adherentOpt.isPresent()) {
            Adherent adherent = adherentOpt.get();
            return new LoginResponse(
                true,
                "Connexion réussie - Adhérent",
                "ADHERENT",
                adherent.getNom(),
                adherent.getPrenom(),
                adherent.getNumeroAdherent()
            );
        }
        
        // Si l'utilisateur existe mais n'est ni adhérent ni bibliothécaire
        return new LoginResponse(false, "Type d'utilisateur non reconnu");
    }
    
    public boolean isBibliothecaire(Long utilisateurId) {
        return bibliothecaireRepository.findByUtilisateurId(utilisateurId).isPresent();
    }
    
    public boolean isAdherent(Long utilisateurId) {
        return adherentRepository.findByUtilisateurId(utilisateurId).isPresent();
    }
} 