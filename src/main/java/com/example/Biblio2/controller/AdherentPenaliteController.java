package com.example.Biblio2.controller;

import com.example.Biblio2.model.PenaliteHistorique;
import com.example.Biblio2.repository.PenaliteHistoriqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/adherent/penalites")
public class AdherentPenaliteController {
    @Autowired
    private PenaliteHistoriqueRepository penaliteHistoriqueRepository;

    // Liste des pénalités de l'adhérent connecté (par numéro d'adhérent)
    @GetMapping
    public String listePenalites(@RequestParam String numeroAdherent, Model model) {
        List<PenaliteHistorique> penalites = penaliteHistoriqueRepository.findByAdherentId(numeroAdherent);
        model.addAttribute("penalites", penalites);
        return "adherent/penalites";
    }

    // Détail d'une pénalité
    @GetMapping("/{id}")
    public String detailPenalite(@PathVariable Long id, Model model) {
        PenaliteHistorique penalite = penaliteHistoriqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pénalité non trouvée"));
        model.addAttribute("penalite", penalite);
        return "adherent/detail-penalite";
    }
} 