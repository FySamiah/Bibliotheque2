package com.example.Biblio2.controller;

import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.service.AdherentService;
import com.example.Biblio2.service.RegleAdherentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/adherents-api")
@CrossOrigin(origins = "*")
public class AdherentApiController {
    
    @Autowired
    private RegleAdherentService regleAdherentService;
    
    @Autowired
    private AdherentService adherentService;
    
    // Récupérer les règles de l'adhérent connecté
    @GetMapping("/regles")
    public ResponseEntity<RegleAdherentDTO> getReglesAdherent() {
        // Pour l'instant, retourner les règles par défaut
        // Dans une vraie application, on récupérerait le type d'adhérent depuis la session
        RegleAdherentDTO regles = regleAdherentService.getReglesByType("etudiant");
        return ResponseEntity.ok(regles);
    }
    
    // Récupérer le quota de l'adhérent connecté
    @GetMapping("/quota")
    public ResponseEntity<Map<String, Object>> getQuotaAdherent() {
        // Pour l'instant, retourner des valeurs par défaut
        // Dans une vraie application, on calculerait ces valeurs
        Map<String, Object> quota = Map.of(
            "nombrePretsEnCours", 0,
            "quotaMaximum", 5
        );
        return ResponseEntity.ok(quota);
    }
} 