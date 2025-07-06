package com.example.Biblio2.controller;

import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.model.Bibliothecaire;
import com.example.Biblio2.model.Utilisateur;
import com.example.Biblio2.repository.BibliothecaireRepository;
import com.example.Biblio2.repository.UtilisateurRepository;
import com.example.Biblio2.service.RegleAdherentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/regles")
public class AdminRegleController {
    
    @Autowired
    private RegleAdherentService regleAdherentService;
    
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    
    @Autowired
    private BibliothecaireRepository bibliothecaireRepository;
    
    // Page principale de gestion des règles
    @GetMapping
    public String reglesPage(HttpSession session, Model model) {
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
        
        return "admin/regles";
    }
    
    // Récupérer les règles actives (AJAX)
    @GetMapping("/actives")
    @ResponseBody
    public List<RegleAdherentDTO> getActiveRegles() {
        return regleAdherentService.getActiveRegles();
    }
    
    // Récupérer une règle par type (AJAX)
    @GetMapping("/type/{type}")
    @ResponseBody
    public RegleAdherentDTO getRegleByType(@PathVariable String type) {
        return regleAdherentService.getRegleByType(type).orElse(null);
    }
} 