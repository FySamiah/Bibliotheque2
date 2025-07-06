package com.example.Biblio2.controller;

import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.service.RegleAdherentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminRegleController {
    
    @Autowired
    private RegleAdherentService regleAdherentService;
    
    // Page de gestion des règles
    @GetMapping("/regles")
    public String reglesPage(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté et est admin
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        String userRole = (String) session.getAttribute("userRole");
        
        if (nomUtilisateur == null || !"ADMIN".equals(userRole)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Récupérer les informations de l'admin
        model.addAttribute("username", nomUtilisateur);
        
        return "admin/regles";
    }
    
    // Récupérer toutes les règles (AJAX)
    @GetMapping("/api/regles")
    @ResponseBody
    public Map<String, RegleAdherentDTO> getAllRegles() {
        return regleAdherentService.getAllRegles();
    }
    
    // Récupérer une règle par type (AJAX)
    @GetMapping("/api/regles/{type}")
    @ResponseBody
    public RegleAdherentDTO getRegleByType(@PathVariable String type) {
        return regleAdherentService.getReglesByType(type);
    }
    
    // Créer une nouvelle règle (AJAX)
    @PostMapping("/api/regles")
    @ResponseBody
    public String createRegle(@RequestBody RegleAdherentDTO regleDTO) {
        try {
            regleAdherentService.saveRegles(regleDTO);
            return "Règle créée avec succès";
        } catch (Exception e) {
            return "Erreur lors de la création: " + e.getMessage();
        }
    }
    
    // Mettre à jour une règle (AJAX)
    @PutMapping("/api/regles/{type}")
    @ResponseBody
    public String updateRegle(@PathVariable String type, @RequestBody RegleAdherentDTO regleDTO) {
        try {
            regleDTO.setTypeAdherent(type);
            regleAdherentService.saveRegles(regleDTO);
            return "Règle mise à jour avec succès";
        } catch (Exception e) {
            return "Erreur lors de la mise à jour: " + e.getMessage();
        }
    }
} 