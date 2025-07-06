package com.example.Biblio2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/adherent")
public class AdherentEmpruntController {
    
    // Page du formulaire d'emprunt
    @GetMapping("/emprunter")
    public String emprunterPage() {
        return "adherent/emprunter";
    }
} 