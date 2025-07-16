package com.example.Biblio2.controller;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.service.AdherentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminAdherentController {
    
    @Autowired
    private AdherentService adherentService;
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    // Page de gestion des adhérents
    @GetMapping("/adherents")
    public String adherentsPage(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté et est admin
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        String userRole = (String) session.getAttribute("userRole");
        
        if (nomUtilisateur == null || !"ADMIN".equals(userRole)) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Ajouter les informations de l'admin au modèle
        model.addAttribute("username", nomUtilisateur);
        
        return "admin/adherents";
    }
    
    // Récupérer tous les adhérents (AJAX)
    @GetMapping("/api/adherents")
    @ResponseBody
    public List<AdherentDTO> getAllAdherents() {
        return adherentService.getAllAdherents();
    }
    
    // Récupérer un adhérent par ID (AJAX)
    @GetMapping("/api/adherents/{id}")
    @ResponseBody
    public AdherentDTO getAdherentById(@PathVariable Long id) {
        Optional<Adherent> adherent = adherentService.getAdherentById(id);
        if (adherent.isPresent()) {
            // Convertir en DTO
            AdherentDTO dto = new AdherentDTO();
            Adherent a = adherent.get();
            dto.setId(a.getId());
            dto.setNumeroAdherent(a.getNumeroAdherent());
            dto.setNom(a.getNom());
            dto.setPrenom(a.getPrenom());
            dto.setTypeAdherent(a.getTypeAdherent());
            dto.setAdresse(a.getAdresse());
            dto.setTelephone(a.getTelephone());
            dto.setStatut(a.getStatut());
            dto.setDateInscription(a.getDateInscription());
            return dto;
        }
        return null;
    }
    
    // Créer un nouvel adhérent (AJAX)
    @PostMapping("/api/adherents")
    @ResponseBody
    public String createAdherent(@RequestBody AdherentDTO adherentDTO) {
        try {
            adherentService.createAdherent(adherentDTO);
            return "Adhérent créé avec succès";
        } catch (Exception e) {
            return "Erreur lors de la création: " + e.getMessage();
        }
    }
    
    // Mettre à jour un adhérent (AJAX)
    @PutMapping("/api/adherents/{id}")
    @ResponseBody
    public String updateAdherent(@PathVariable Long id, @RequestBody AdherentDTO adherentDTO) {
        try {
            adherentService.updateAdherent(id, adherentDTO);
            return "Adhérent mis à jour avec succès";
        } catch (Exception e) {
            return "Erreur lors de la mise à jour: " + e.getMessage();
        }
    }
    
    // Désactiver un adhérent (AJAX)
    @PostMapping("/api/adherents/{id}/desactiver")
    @ResponseBody
    public String desactiverAdherent(@PathVariable Long id) {
        try {
            adherentService.desactiverAdherent(id);
            return "Adhérent désactivé avec succès";
        } catch (Exception e) {
            return "Erreur lors de la désactivation: " + e.getMessage();
        }
    }
} 
package com.example.Biblio2.controller;

import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.repository.AdherentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin/adherents")
public class AdminAdherentController {

    @Autowired
    private AdherentRepository adherentRepository;

    @GetMapping
    public String listeAdherents(Model model) {
        List<Adherent> adherents = adherentRepository.findAll();
        model.addAttribute("adherents", adherents);
        return "admin/adherents";
    }
} 