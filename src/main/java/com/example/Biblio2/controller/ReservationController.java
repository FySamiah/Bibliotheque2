package com.example.Biblio2.controller;

import com.example.Biblio2.model.Reservation;
import com.example.Biblio2.service.ReservationService;
import com.example.Biblio2.service.AdherentService;
import com.example.Biblio2.service.LivreService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/reservation")
public class ReservationController {
    @Autowired
    private ReservationService reservationService;
    @Autowired
    private AdherentService adherentService;
    @Autowired
    private LivreService livreService;

    // Formulaire de création de réservation (adhérent)
    @GetMapping("/creer")
    public String afficherFormulaireCreerReservation(Model model) {
        model.addAttribute("adherents", adherentService.getAllAdherents());
        model.addAttribute("livres", livreService.getAllLivres());
        return "reservation/creer-reservation";
    }

    @PostMapping("/creer")
    public String creerReservation(@RequestParam Long adherentId, @RequestParam Long livreId, RedirectAttributes redirectAttributes) {
        try {
            reservationService.creerReservation(adherentId, livreId);
            redirectAttributes.addFlashAttribute("success", "Réservation créée avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/reservation/creer";
    }

    // Liste des réservations de l'adhérent
    @GetMapping("/mes-reservations")
    public String listerReservationsAdherent(@RequestParam Long adherentId, Model model) {
        List<Reservation> reservations = reservationService.getReservationsByAdherent(adherentId);
        model.addAttribute("reservations", reservations);
        return "reservation/mes-reservations";
    }

    // Liste des réservations à valider (admin)
    @GetMapping("/a-valider")
    public String listerReservationsAValider(Model model) {
        List<Reservation> reservations = reservationService.getReservationsByStatut("en_attente");
        model.addAttribute("reservations", reservations);
        return "reservation/a-valider";
    }

    // Valider une réservation (admin)
    @PostMapping("/valider")
    public String validerReservation(@RequestParam Long reservationId, RedirectAttributes redirectAttributes) {
        try {
            reservationService.validerReservation(reservationId);
            redirectAttributes.addFlashAttribute("success", "Réservation validée et prêt créé !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/reservation/a-valider";
    }

    // Annuler une réservation (admin)
    @PostMapping("/annuler")
    public String annulerReservation(@RequestParam Long reservationId, @RequestParam String motif, RedirectAttributes redirectAttributes) {
        try {
            reservationService.annulerReservation(reservationId, motif);
            redirectAttributes.addFlashAttribute("success", "Réservation annulée.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/reservation/a-valider";
    }
} 