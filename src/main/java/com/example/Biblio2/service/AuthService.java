package com.example.Biblio2.service;

import com.example.Biblio2.dto.LoginRequest;
import com.example.Biblio2.dto.LoginResponse;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.model.Bibliothecaire;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.repository.BibliothecaireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    @Autowired
    private BibliothecaireRepository bibliothecaireRepository;
    
    public LoginResponse authenticate(LoginRequest loginRequest) {
        String nom = loginRequest.getNom();
        String motDePasse = loginRequest.getMotDePasse();
        
        // Pour l'instant, accepter n'importe quel mot de passe
        // Dans une vraie application, il faudrait vérifier le mot de passe
        
        // Vérifier si c'est un bibliothécaire
        Optional<Bibliothecaire> bibliothecaireOpt = bibliothecaireRepository.findByMatricule(nom);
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
        Optional<Adherent> adherentOpt = adherentRepository.findByNumeroAdherent(nom);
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
        
        // Si aucun utilisateur trouvé
        return new LoginResponse(false, "Nom d'utilisateur ou mot de passe incorrect");
    }
    
    public boolean isBibliothecaire(String matricule) {
        return bibliothecaireRepository.findByMatricule(matricule).isPresent();
    }
    
    public boolean isAdherent(String numeroAdherent) {
        return adherentRepository.findByNumeroAdherent(numeroAdherent).isPresent();
    }
} 