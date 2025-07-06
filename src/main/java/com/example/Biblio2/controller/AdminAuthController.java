package com.example.Biblio2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminAuthController {
    
    // Page dashboard admin (protégée)
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        String userRole = (String) session.getAttribute("userRole");
        
        if (nomUtilisateur == null || !"ADMIN".equals(userRole)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations de l'admin au modèle
        model.addAttribute("username", nomUtilisateur);
        
        return "admin/dashboard";
    }
    
    // Page de gestion des livres (protégée)
    @GetMapping("/livres")
    public String gestionLivres(HttpSession session, Model model) {
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        String userRole = (String) session.getAttribute("userRole");
        
        if (nomUtilisateur == null || !"ADMIN".equals(userRole)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations de l'admin au modèle
        model.addAttribute("username", nomUtilisateur);
        
        return "admin/livres";
    }
    
    // Déconnexion
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
} 