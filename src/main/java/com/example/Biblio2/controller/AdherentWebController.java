package com.example.Biblio2.controller;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.dto.PretDTO;
import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.service.AdherentService;
import com.example.Biblio2.service.PretService;
import com.example.Biblio2.service.RegleAdherentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/adherent")
public class AdherentWebController {
    
    @Autowired
    private AdherentService adherentService;
    
    @Autowired
    private PretService pretService;
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    @Autowired
    private RegleAdherentService regleAdherentService;
    
    // Page principale de l'adhérent
    @GetMapping("/dashboard")
    public String adherentDashboard(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Pour l'instant, utiliser le nom d'utilisateur comme numéro d'adhérent
        // Dans une vraie application, il faudrait une table de liaison
        Optional<Adherent> adherent = adherentRepository.findByNumeroAdherent(nomUtilisateur);
        if (adherent.isPresent()) {
            model.addAttribute("adherent", adherent.get());
            model.addAttribute("username", adherent.get().getPrenom() + " " + adherent.get().getNom());
        } else {
            // Si l'adhérent n'existe pas, créer un adhérent par défaut
            Adherent defaultAdherent = new Adherent(nomUtilisateur, nomUtilisateur, "Utilisateur", "etudiant");
            adherentRepository.save(defaultAdherent);
            model.addAttribute("adherent", defaultAdherent);
            model.addAttribute("username", defaultAdherent.getPrenom() + " " + defaultAdherent.getNom());
        }
        
        return "adherent/dashboard";
    }
    
    // Page des prêts de l'adhérent
    @GetMapping("/prets")
    public String adherentPrets(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Récupérer les informations de l'adhérent
        Optional<Adherent> adherent = adherentRepository.findByNumeroAdherent(nomUtilisateur);
        if (adherent.isPresent()) {
            model.addAttribute("adherent", adherent.get());
            model.addAttribute("username", adherent.get().getPrenom() + " " + adherent.get().getNom());
        } else {
            // Créer un adhérent par défaut
            Adherent defaultAdherent = new Adherent(nomUtilisateur, nomUtilisateur, "Utilisateur", "etudiant");
            adherentRepository.save(defaultAdherent);
            model.addAttribute("adherent", defaultAdherent);
            model.addAttribute("username", defaultAdherent.getPrenom() + " " + defaultAdherent.getNom());
        }
        
        return "adherent/prets";
    }
    
    // Page de liste des livres
    @GetMapping("/livres")
    public String adherentLivres(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Récupérer les informations de l'adhérent
        Optional<Adherent> adherent = adherentRepository.findByNumeroAdherent(nomUtilisateur);
        if (adherent.isPresent()) {
            model.addAttribute("adherent", adherent.get());
            model.addAttribute("username", adherent.get().getPrenom() + " " + adherent.get().getNom());
        } else {
            // Créer un adhérent par défaut
            Adherent defaultAdherent = new Adherent(nomUtilisateur, nomUtilisateur, "Utilisateur", "etudiant");
            adherentRepository.save(defaultAdherent);
            model.addAttribute("adherent", defaultAdherent);
            model.addAttribute("username", defaultAdherent.getPrenom() + " " + defaultAdherent.getNom());
        }
        
        return "adherent/livres";
    }
    
    // Page de création de prêt
    @GetMapping("/nouveau-pret")
    public String nouveauPret(HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Récupérer les informations de l'adhérent
        Optional<Adherent> adherent = adherentRepository.findByNumeroAdherent(nomUtilisateur);
        if (adherent.isPresent()) {
            model.addAttribute("adherent", adherent.get());
            model.addAttribute("username", adherent.get().getPrenom() + " " + adherent.get().getNom());
        } else {
            // Créer un adhérent par défaut
            Adherent defaultAdherent = new Adherent(nomUtilisateur, nomUtilisateur, "Utilisateur", "etudiant");
            adherentRepository.save(defaultAdherent);
            model.addAttribute("adherent", defaultAdherent);
            model.addAttribute("username", defaultAdherent.getPrenom() + " " + defaultAdherent.getNom());
        }
        
        return "adherent/nouveau-pret";
    }
    
    // Page d'erreur pour les règles non respectées
    @GetMapping("/erreur")
    public String erreurPret(@RequestParam String message, HttpSession session, Model model) {
        // Vérifier si l'utilisateur est connecté
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return "redirect:/login?error=unauthorized";
        }
        
        // Récupérer les informations de l'adhérent
        Optional<Adherent> adherent = adherentRepository.findByNumeroAdherent(nomUtilisateur);
        if (adherent.isPresent()) {
            model.addAttribute("adherent", adherent.get());
            model.addAttribute("username", adherent.get().getPrenom() + " " + adherent.get().getNom());
        } else {
            // Créer un adhérent par défaut
            Adherent defaultAdherent = new Adherent(nomUtilisateur, nomUtilisateur, "Utilisateur", "etudiant");
            adherentRepository.save(defaultAdherent);
            model.addAttribute("adherent", defaultAdherent);
            model.addAttribute("username", defaultAdherent.getPrenom() + " " + defaultAdherent.getNom());
        }
        
        model.addAttribute("errorMessage", message);
        return "adherent/erreur";
    }
    
    // Récupérer les prêts de l'adhérent (AJAX)
    @GetMapping("/mes-prets")
    @ResponseBody
    public List<PretDTO> getMesPrets(HttpSession session) {
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return List.of();
        }
        
        Optional<Adherent> adherent = adherentRepository.findByNumeroAdherent(nomUtilisateur);
        if (adherent.isEmpty()) {
            return List.of();
        }
        
        return pretService.getPretsByAdherent(adherent.get().getId());
    }
    
    // Récupérer les informations de l'adhérent (AJAX)
    @GetMapping("/api/adherents/mes-informations")
    @ResponseBody
    public AdherentDTO getMesInformations(HttpSession session) {
        String nomUtilisateur = (String) session.getAttribute("nomUtilisateur");
        if (nomUtilisateur == null) {
            return null;
        }
        
        Optional<Adherent> adherent = adherentRepository.findByNumeroAdherent(nomUtilisateur);
        if (adherent.isEmpty()) {
            return null;
        }
        
        Adherent a = adherent.get();
        AdherentDTO dto = new AdherentDTO();
        dto.setId(a.getId());
        dto.setNumeroAdherent(a.getNumeroAdherent());
        dto.setNom(a.getNom());
        dto.setPrenom(a.getPrenom());
        dto.setTypeAdherent(a.getTypeAdherent());
        dto.setAdresse(a.getAdresse());
        dto.setTelephone(a.getTelephone());
        dto.setStatut(a.getStatut());
        dto.setDateInscription(a.getDateInscription());
        dto.setQuotaActuel(a.getQuotaActuel());
        dto.setQuotaMaximum(a.getQuotaMaximum());
        
        return dto;
    }
    
    // Récupérer les règles par type d'adhérent (AJAX)
    @GetMapping("/api/regles-adherents/type/{type}")
    @ResponseBody
    public RegleAdherentDTO getReglesByType(@PathVariable String type) {
        try {
            return regleAdherentService.getReglesByType(type);
        } catch (Exception e) {
            // Retourner des valeurs par défaut si le service n'est pas disponible
            RegleAdherentDTO defaultRegle = new RegleAdherentDTO();
            defaultRegle.setTypeAdherent(type);
            defaultRegle.setDureeEmpruntJours(21);
            defaultRegle.setNombreProlongationsMax(2);
            defaultRegle.setDureeProlongationJours(7);
            defaultRegle.setAmendeParJour(new java.math.BigDecimal("0.50"));
            defaultRegle.setQuotaMaximum(5);
            return defaultRegle;
        }
    }
} 