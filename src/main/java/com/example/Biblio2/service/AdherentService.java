package com.example.Biblio2.service;

import com.example.Biblio2.dto.AdherentDTO;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.repository.AdherentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdherentService {
    @Autowired
    private AdherentRepository adherentRepository;

    public List<AdherentDTO> getAllAdherents() {
        List<Adherent> adherents = adherentRepository.findAll();
        return adherents.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private AdherentDTO convertToDTO(Adherent adherent) {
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
} 