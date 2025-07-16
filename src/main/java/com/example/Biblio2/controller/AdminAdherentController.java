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