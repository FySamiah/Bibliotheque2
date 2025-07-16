package com.example.Biblio2.controller;

import com.example.Biblio2.model.Quota;
import com.example.Biblio2.repository.QuotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin/quotas")
public class AdminQuotaController {
    @Autowired
    private QuotaRepository quotaRepository;

    @GetMapping
    public String listeQuotas(Model model) {
        List<Quota> quotas = quotaRepository.findAll();
        model.addAttribute("quotas", quotas);
        return "admin/quotas";
    }
} 