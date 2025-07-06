package com.example.Biblio2.controller;

import com.example.Biblio2.model.Bibliothecaire;
import com.example.Biblio2.model.Utilisateur;
import com.example.Biblio2.repository.BibliothecaireRepository;
import com.example.Biblio2.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminAuthController {
    
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    
    @Autowired
    private BibliothecaireRepository bibliothecaireRepository;
    
    // Vérifier si l'utilisateur est un bibliothécaire
    private boolean isBibliothecaire(String nom) {
        Optional<Utilisateur> utilisateur = utilisateurRepository.findByNom(nom);
        if (utilisateur.isPresent()) {
            return bibliothecaireRepository.findByUtilisateurId(utilisateur.get().getId()).isPresent();
        }
        return false;
    }
    
    // Page dashboard admin (protégée)
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        
        if (nomUtilisateur == null || !isBibliothecaire(nomUtilisateur)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations du bibliothécaire au modèle
        Optional<Utilisateur> utilisateur = utilisateurRepository.findByNom(nomUtilisateur);
        if (utilisateur.isPresent()) {
            Optional<Bibliothecaire> bibliothecaire = bibliothecaireRepository.findByUtilisateurId(utilisateur.get().getId());
            if (bibliothecaire.isPresent()) {
                model.addAttribute("bibliothecaire", bibliothecaire.get());
                model.addAttribute("username", bibliothecaire.get().getPrenom() + " " + bibliothecaire.get().getNom());
            }
        }
        
        return "admin/dashboard";
    }
    
    // Page de gestion des livres (protégée)
    @GetMapping("/livres")
    public String gestionLivres(HttpSession session, Model model) {
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        
        if (nomUtilisateur == null || !isBibliothecaire(nomUtilisateur)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations du bibliothécaire au modèle
        Optional<Utilisateur> utilisateur = utilisateurRepository.findByNom(nomUtilisateur);
        if (utilisateur.isPresent()) {
            Optional<Bibliothecaire> bibliothecaire = bibliothecaireRepository.findByUtilisateurId(utilisateur.get().getId());
            if (bibliothecaire.isPresent()) {
                model.addAttribute("bibliothecaire", bibliothecaire.get());
                model.addAttribute("username", bibliothecaire.get().getPrenom() + " " + bibliothecaire.get().getNom());
            }
        }
        
        return "admin/livres";
    }
    
    // Déconnexion
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
} 