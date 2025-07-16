package com.example.Biblio2.controller;

import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.model.Abonnement;
import com.example.Biblio2.model.PenaliteHistorique;
import com.example.Biblio2.model.Reservation;
import com.example.Biblio2.model.Pret;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.repository.AbonnementRepository;
import com.example.Biblio2.repository.PenaliteHistoriqueRepository;
import com.example.Biblio2.repository.ReservationRepository;
import com.example.Biblio2.repository.PretRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/adherent/dashboard")
public class AdherentDashboardController {
    @Autowired
    private AdherentRepository adherentRepository;
    @Autowired
    private ReservationRepository reservationRepository;
    @Autowired
    private PenaliteHistoriqueRepository penaliteHistoriqueRepository;
    @Autowired
    private AbonnementRepository abonnementRepository;
    @Autowired
    private PretRepository pretRepository;

    @GetMapping
    public String dashboard(@RequestParam String numeroAdherent, Model model) {
        Adherent adherent = adherentRepository.findByNumeroAdherent(numeroAdherent).orElse(null);
        if (adherent == null) {
            model.addAttribute("error", "Adhérent non trouvé");
            return "adherent/dashboard";
        }
        List<Reservation> reservations = reservationRepository.findByAdherentId(adherent.getId());
        List<PenaliteHistorique> penalites = penaliteHistoriqueRepository.findByAdherentId(numeroAdherent);
        Abonnement abonnement = abonnementRepository.findAll().stream().filter(a -> numeroAdherent.equals(a.getAdherentId())).findFirst().orElse(null);
        List<Pret> prets = pretRepository.findByAdherentId(adherent.getId());
        model.addAttribute("adherent", adherent);
        model.addAttribute("reservations", reservations);
        model.addAttribute("penalites", penalites);
        model.addAttribute("abonnement", abonnement);
        model.addAttribute("prets", prets);
        return "adherent/dashboard";
    }
} 