package com.example.Biblio2.controller;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.dto.ExemplaireDTO;
import com.example.Biblio2.dto.LivreDTO;
import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.service.AdherentService;
import com.example.Biblio2.service.ExemplaireService;
import com.example.Biblio2.service.LivreService;
import com.example.Biblio2.service.PretService;
import com.example.Biblio2.service.RegleAdherentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/pret")
public class PretWebController {

    @Autowired
    private PretService pretService;

    @Autowired
    private ExemplaireService exemplaireService;

    @Autowired
    private LivreService livreService;

    @Autowired
    private AdherentService adherentService;

    @Autowired
    private RegleAdherentService regleAdherentService;

    @GetMapping("/creer")
    public String afficherFormulaireCreerPret(
            @RequestParam Long exemplaireId,
            @RequestParam(required = false) Long adherentId,
            HttpSession session,
            Model model) {

        // Récupérer l'adhérent connecté depuis la session
        String numeroAdherent = (String) session.getAttribute("numeroAdherent");
        if (numeroAdherent == null) {
            return "redirect:/login";
        }

        var adherentOpt = adherentService.getAdherentByNumero(numeroAdherent);
        if (adherentOpt.isEmpty()) {
            return "redirect:/login";
        }
        AdherentDTO adherent = convertToDTO(adherentOpt.get());

        // Récupérer l'exemplaire
        var exemplaireOpt = exemplaireService.getExemplaireById(exemplaireId);
        if (exemplaireOpt.isEmpty()) {
            return "redirect:/adherent/livres";
        }
        ExemplaireDTO exemplaire = exemplaireOpt.get();

        // Récupérer le livre
        var livreOpt = livreService.getLivreById(exemplaire.getLivreId());
        if (livreOpt.isEmpty()) {
            return "redirect:/adherent/livres";
        }
        LivreDTO livre = convertToDTO(livreOpt.get());

        // Récupérer les règles pour le type d'adhérent
        RegleAdherentDTO regles = regleAdherentService.getReglesByType(adherent.getTypeAdherent());

        model.addAttribute("exemplaireId", exemplaireId);
        model.addAttribute("adherentId", adherent.getId());
        model.addAttribute("exemplaire", exemplaire);
        model.addAttribute("livre", livre);
        model.addAttribute("adherent", adherent);
        model.addAttribute("regles", regles);

        return "pret/creer-pret";
    }

    @PostMapping("/creer")
    public String creerPret(
            @RequestParam Long exemplaireId,
            @RequestParam Long adherentId,
            @RequestParam String dateDebut,
            @RequestParam String dateFinPrevue,
            @RequestParam String typePret,
            @RequestParam(required = false) String notes,
            RedirectAttributes redirectAttributes) {

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate debut = LocalDate.parse(dateDebut, formatter);
            LocalDate finPrevue = LocalDate.parse(dateFinPrevue, formatter);

            // Créer le DTO du prêt
            var pretDTO = new com.example.Biblio2.dto.PretDTO();
            pretDTO.setAdherentId(adherentId);
            pretDTO.setExemplaireId(exemplaireId);
            pretDTO.setDateDebut(debut);
            pretDTO.setDateFinPrevue(finPrevue);
            pretDTO.setTypePret(typePret);
            pretDTO.setNotes(notes);

            // Créer le prêt
            pretService.createPret(pretDTO);

            redirectAttributes.addFlashAttribute("success", "Prêt créé avec succès !");
            return "redirect:/adherent/prets";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la création du prêt : " + e.getMessage());
            return "redirect:/adherent/livres";
        }
    }

    @GetMapping("/retour")
    public String afficherFormulaireRetourPret(HttpSession session, Model model) {
        String numeroAdherent = (String) session.getAttribute("numeroAdherent");
        if (numeroAdherent == null) {
            return "redirect:/login";
        }
        var adherentOpt = adherentService.getAdherentByNumero(numeroAdherent);
        if (adherentOpt.isEmpty()) {
            return "redirect:/login";
        }
        var adherent = adherentOpt.get();
        // Récupérer les prêts en cours de l'adhérent
        var pretsEnCours = pretService.getPretsEnCoursByAdherent(adherent.getId());
        model.addAttribute("pretsEnCours", pretsEnCours);
        return "pret/retour-pret";
    }

    @PostMapping("/retour")
    public String enregistrerRetourPret(@RequestParam Long pretId, RedirectAttributes redirectAttributes) {
        try {
            pretService.retournerPret(pretId);
            redirectAttributes.addFlashAttribute("success", "Retour enregistré avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors du retour : " + e.getMessage());
        }
        return "redirect:/pret/retour";
    }

    @GetMapping("/demande-prolongement")
    public String afficherFormulaireDemandeProlongement(HttpSession session, Model model) {
        String numeroAdherent = (String) session.getAttribute("numeroAdherent");
        if (numeroAdherent == null) {
            return "redirect:/login";
        }
        var adherentOpt = adherentService.getAdherentByNumero(numeroAdherent);
        if (adherentOpt.isEmpty()) {
            return "redirect:/login";
        }
        var adherent = adherentOpt.get();
        // Récupérer les prêts en cours prolongeables (nombreProlongations < max)
        var pretsEnCours = pretService.getPretsEnCoursByAdherent(adherent.getId());
        model.addAttribute("pretsEnCours", pretsEnCours);
        return "pret/demande-prolongement";
    }

    @PostMapping("/demande-prolongement")
    public String enregistrerDemandeProlongement(@RequestParam Long pretId,
                                                 @RequestParam String nouvelleDateFin,
                                                 RedirectAttributes redirectAttributes) {
        try {
            pretService.demanderProlongement(pretId, nouvelleDateFin);
            redirectAttributes.addFlashAttribute("success", "Demande de prolongement envoyée !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la demande : " + e.getMessage());
        }
        return "redirect:/pret/demande-prolongement";
    }

    // Méthode utilitaire pour convertir Adherent en AdherentDTO
    private AdherentDTO convertToDTO(com.example.Biblio2.model.Adherent adherent) {
        AdherentDTO dto = new AdherentDTO();
        dto.setId(adherent.getId());
        dto.setNumeroAdherent(adherent.getNumeroAdherent());
        dto.setNom(adherent.getNom());
        dto.setPrenom(adherent.getPrenom());
        dto.setTypeAdherent(adherent.getTypeAdherent());
        dto.setAdresse(adherent.getAdresse());
        dto.setTelephone(adherent.getTelephone());
        dto.setStatut(adherent.getStatut());
        dto.setDateInscription(adherent.getDateInscription());
        dto.setQuotaActuel(adherent.getQuotaActuel());
        dto.setQuotaMaximum(adherent.getQuotaMaximum());
        return dto;
    }

    // Méthode utilitaire pour convertir Livre en LivreDTO
    private LivreDTO convertToDTO(com.example.Biblio2.model.Livre livre) {
        LivreDTO dto = new LivreDTO();
        dto.setId(livre.getId());
        dto.setTitre(livre.getTitre());
        dto.setAuteur(livre.getAuteur());
        dto.setIsbn(livre.getIsbn());
        dto.setAnneePublication(livre.getAnneePublication());
        dto.setNombreExemplaires(livre.getNombreExemplaires());
        dto.setAgeMinimum(livre.getAgeMinimum());
        dto.setGenre(livre.getGenre());
        dto.setEditeur(livre.getEditeur());
        dto.setLangue(livre.getLangue());
        return dto;
    }
} 