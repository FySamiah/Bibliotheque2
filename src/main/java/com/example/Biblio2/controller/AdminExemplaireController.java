package com.example.Biblio2.controller;

import com.example.Biblio2.dto.ExemplaireDTO;
import com.example.Biblio2.dto.LivreResponseDTO;
import com.example.Biblio2.model.Bibliothecaire;
import com.example.Biblio2.model.Utilisateur;
import com.example.Biblio2.repository.BibliothecaireRepository;
import com.example.Biblio2.repository.UtilisateurRepository;
import com.example.Biblio2.service.ExemplaireService;
import com.example.Biblio2.service.LivreService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/exemplaires")
public class AdminExemplaireController {
    
    @Autowired
    private ExemplaireService exemplaireService;
    
    @Autowired
    private LivreService livreService;
    
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    
    @Autowired
    private BibliothecaireRepository bibliothecaireRepository;
    
    // Page principale de gestion des exemplaires
    @GetMapping
    public String exemplairesPage(HttpSession session, Model model) {
        // SUPPRESSION DU CONTROLE D'ACCES POUR DEV
        model.addAttribute("username", "Admin Test");
        List<ExemplaireDTO> exemplaires = exemplaireService.getAllExemplaires();
        model.addAttribute("exemplaires", exemplaires);
        List<LivreResponseDTO> livres = livreService.getAllLivres();
        model.addAttribute("livres", livres);
        return "admin/exemplaires";
    }
    
    // Récupérer les exemplaires d'un livre spécifique (AJAX)
    @GetMapping("/livre/{livreId}")
    @ResponseBody
    public List<ExemplaireDTO> getExemplairesByLivre(@PathVariable Long livreId) {
        return exemplaireService.getExemplairesByLivreId(livreId);
    }
    
    // Récupérer les exemplaires par statut (AJAX)
    @GetMapping("/statut/{statut}")
    @ResponseBody
    public List<ExemplaireDTO> getExemplairesByStatut(@PathVariable String statut) {
        return exemplaireService.getExemplairesByStatut(statut);
    }
} 