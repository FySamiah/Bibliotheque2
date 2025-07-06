package com.example.Biblio2.controller;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.model.Bibliothecaire;
import com.example.Biblio2.model.Utilisateur;
import com.example.Biblio2.repository.BibliothecaireRepository;
import com.example.Biblio2.repository.UtilisateurRepository;
import com.example.Biblio2.service.AdherentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/adherents")
public class AdminAdherentController {
    
    @Autowired
    private AdherentService adherentService;
    
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    
    @Autowired
    private BibliothecaireRepository bibliothecaireRepository;
    
    // Page principale de gestion des adhérents
    @GetMapping
    public String adherentsPage(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté et est admin
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Vérifier si c'est un bibliothécaire
        Optional<Utilisateur> utilisateur = utilisateurRepository.findByNom(nomUtilisateur);
        if (utilisateur.isEmpty() || !bibliothecaireRepository.findByUtilisateurId(utilisateur.get().getId()).isPresent()) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations du bibliothécaire au modèle
        Optional<Bibliothecaire> bibliothecaire = bibliothecaireRepository.findByUtilisateurId(utilisateur.get().getId());
        if (bibliothecaire.isPresent()) {
            model.addAttribute("bibliothecaire", bibliothecaire.get());
            model.addAttribute("username", bibliothecaire.get().getPrenom() + " " + bibliothecaire.get().getNom());
        }
        
        return "admin/adherents";
    }
    
    // Récupérer les adhérents par statut (AJAX)
    @GetMapping("/statut/{statut}")
    @ResponseBody
    public List<AdherentDTO> getAdherentsByStatut(@PathVariable String statut) {
        return adherentService.getAdherentsByStatut(statut);
    }
    
    // Récupérer les adhérents par type (AJAX)
    @GetMapping("/type/{type}")
    @ResponseBody
    public List<AdherentDTO> getAdherentsByType(@PathVariable String type) {
        return adherentService.getAdherentsByType(type);
    }
} 