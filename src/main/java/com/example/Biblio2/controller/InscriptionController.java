package com.example.Biblio2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InscriptionController {
    
    // Page d'inscription des adhérents
    @GetMapping("/inscription")
    public String inscriptionPage() {
        return "inscription";
    }
} 