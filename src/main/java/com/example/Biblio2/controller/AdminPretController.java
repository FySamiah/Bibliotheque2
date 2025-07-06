package com.example.Biblio2.controller;

import com.example.Biblio2.dto.PretDTO;
import com.example.Biblio2.service.PretService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/prets")
public class AdminPretController {
    
    @Autowired
    private PretService pretService;
    
    // Page principale de gestion des prêts
    @GetMapping
    public String pretsPage(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté et est admin
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        String userRole = (String) session.getAttribute("userRole");
        
        if (nomUtilisateur == null || !"ADMIN".equals(userRole)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations de l'admin au modèle
        model.addAttribute("username", nomUtilisateur);
        
        return "admin/prets";
    }
    
    // Page de création de prêt (admin)
    @GetMapping("/nouveau")
    public String nouveauPretAdmin(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté et est admin
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        String userRole = (String) session.getAttribute("userRole");
        
        if (nomUtilisateur == null || !"ADMIN".equals(userRole)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations de l'admin au modèle
        model.addAttribute("username", nomUtilisateur);
        
        return "admin/nouveau-pret";
    }
    
    // Page d'erreur pour les règles non respectées (admin)
    @GetMapping("/erreur")
    public String erreurPretAdmin(@RequestParam String message, HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté et est admin
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        String userRole = (String) session.getAttribute("userRole");
        
        if (nomUtilisateur == null || !"ADMIN".equals(userRole)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations de l'admin au modèle
        model.addAttribute("username", nomUtilisateur);
        
        model.addAttribute("errorMessage", message);
        return "admin/erreur-pret";
    }
    
    // Récupérer tous les prêts (AJAX)
    @GetMapping("/tous")
    @ResponseBody
    public List<PretDTO> getAllPrets() {
        return pretService.getAllPrets();
    }
    
    // Récupérer les prêts en retard (AJAX)
    @GetMapping("/en-retard")
    @ResponseBody
    public List<PretDTO> getPretsEnRetard() {
        return pretService.getPretsEnRetard();
    }
} 