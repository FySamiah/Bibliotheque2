package com.example.Biblio2.service;

import com.example.Biblio2.dto.PretDTO;
import com.example.Biblio2.dto.RegleAdherentDTO;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.model.Exemplaire;
import com.example.Biblio2.model.Pret;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.repository.ExemplaireRepository;
import com.example.Biblio2.repository.PretRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PretService {
    
    @Autowired
    private PretRepository pretRepository;
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    @Autowired
    private ExemplaireRepository exemplaireRepository;
    
    @Autowired
    private RegleAdherentService regleAdherentService;
    
    // Récupérer tous les prêts
    public List<PretDTO> getAllPrets() {
        List<Pret> prets = pretRepository.findAllWithDetails();
        return prets.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer les prêts d'un adhérent
    public List<PretDTO> getPretsByAdherent(Long adherentId) {
        List<Pret> prets = pretRepository.findPretsWithDetailsByAdherent(adherentId);
        return prets.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer un prêt par ID
    public Optional<PretDTO> getPretById(Long id) {
        Optional<Pret> pret = pretRepository.findById(id);
        return pret.map(this::convertToDTO);
    }
    
    // Récupérer les prêts en cours d'un adhérent
    public List<PretDTO> getPretsEnCoursByAdherent(Long adherentId) {
        List<Pret> prets = pretRepository.findByAdherentIdAndStatut(adherentId, "en_cours");
        return prets.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer les prêts en retard
    public List<PretDTO> getPretsEnRetard() {
        List<Pret> prets = pretRepository.findPretsEnRetard(LocalDate.now());
        return prets.stream().map(this::convertToDTO).toList();
    }
    
    // Créer un nouveau prêt avec validation complète
    public PretDTO createPret(PretDTO pretDTO) {
        // Validation des données de base
        validatePretData(pretDTO);
        
        // Récupérer l'adhérent
        Optional<Adherent> adherent = adherentRepository.findById(pretDTO.getAdherentId());
        if (adherent.isEmpty()) {
            throw new RuntimeException("Adhérent non trouvé");
        }
        
        // Récupérer l'exemplaire
        Optional<Exemplaire> exemplaire = exemplaireRepository.findById(pretDTO.getExemplaireId());
        if (exemplaire.isEmpty()) {
            throw new RuntimeException("Exemplaire non trouvé");
        }
        
        // Validation des règles métier
        validatePretRules(adherent.get(), exemplaire.get(), pretDTO);
        
        // Créer le prêt
        Pret pret = new Pret();
        pret.setAdherent(adherent.get());
        pret.setExemplaire(exemplaire.get());
        pret.setDateDebut(pretDTO.getDateDebut());
        pret.setDateFinPrevue(pretDTO.getDateFinPrevue());
        pret.setTypePret(pretDTO.getTypePret());
        pret.setStatut("en_cours");
        pret.setNombreProlongations(0);
        pret.setAmende(0.0);
        pret.setDateCreation(java.time.LocalDateTime.now());
        pret.setNotes(pretDTO.getNotes());
        
        // Mettre à jour le quota de l'adhérent
        adherent.get().setQuotaActuel(adherent.get().getQuotaActuel() + 1);
        adherentRepository.save(adherent.get());
        
        // Mettre à jour le statut de l'exemplaire
        exemplaire.get().setStatut("emprunte");
        exemplaireRepository.save(exemplaire.get());
        
        Pret savedPret = pretRepository.save(pret);
        return convertToDTO(savedPret);
    }
    
    // Retourner un prêt
    public Pret retournerPret(Long pretId) {
        Optional<Pret> pretOpt = pretRepository.findById(pretId);
        if (pretOpt.isEmpty()) {
            throw new RuntimeException("Prêt non trouvé");
        }
        
        Pret pret = pretOpt.get();
        
        // Vérifier que le prêt est en cours
        if (!"en_cours".equals(pret.getStatut())) {
            throw new RuntimeException("Ce prêt n'est pas en cours");
        }
        
        // Calculer l'amende si en retard
        LocalDate dateActuelle = LocalDate.now();
        if (dateActuelle.isAfter(pret.getDateFinPrevue())) {
            long joursRetard = ChronoUnit.DAYS.between(pret.getDateFinPrevue(), dateActuelle);
            // Récupérer la règle pour calculer l'amende
            RegleAdherentDTO regle = regleAdherentService.getReglesByType(pret.getAdherent().getTypeAdherent());
            double amendeParJour = regle.getAmendeParJour().doubleValue();
            pret.setAmende(joursRetard * amendeParJour);
        }
        
        // Mettre à jour le prêt
        pret.setStatut("retourne");
        pret.setDateRetourEffective(dateActuelle);
        
        // Mettre à jour le quota de l'adhérent
        Adherent adherent = pret.getAdherent();
        adherent.setQuotaActuel(adherent.getQuotaActuel() - 1);
        adherentRepository.save(adherent);
        
        // Mettre à jour le statut de l'exemplaire
        Exemplaire exemplaire = pret.getExemplaire();
        exemplaire.setStatut("disponible");
        exemplaireRepository.save(exemplaire);
        
        return pretRepository.save(pret);
    }
    
    // Prolonger un prêt
    public Pret prolongerPret(Long pretId) {
        Optional<Pret> pretOpt = pretRepository.findById(pretId);
        if (pretOpt.isEmpty()) {
            throw new RuntimeException("Prêt non trouvé");
        }
        
        Pret pret = pretOpt.get();
        
        // Vérifier que le prêt est en cours
        if (!"en_cours".equals(pret.getStatut())) {
            throw new RuntimeException("Ce prêt n'est pas en cours");
        }
        
        // Récupérer la règle pour l'adhérent
        RegleAdherentDTO regle = regleAdherentService.getReglesByType(pret.getAdherent().getTypeAdherent());
        
        // Vérifier le nombre de prolongations
        if (pret.getNombreProlongations() >= regle.getNombreProlongationsMax()) {
            throw new RuntimeException("Nombre maximum de prolongations atteint");
        }
        
        // Prolonger le prêt
        pret.setDateFinPrevue(pret.getDateFinPrevue().plusDays(regle.getDureeProlongationJours()));
        pret.setNombreProlongations(pret.getNombreProlongations() + 1);
        
        return pretRepository.save(pret);
    }
    
    // Demander un prolongement de prêt
    public void demanderProlongement(Long pretId, String nouvelleDateFinStr) {
        Optional<Pret> pretOpt = pretRepository.findById(pretId);
        if (pretOpt.isEmpty()) {
            throw new RuntimeException("Prêt non trouvé");
        }
        Pret pret = pretOpt.get();
        if (!"en_cours".equals(pret.getStatut())) {
            throw new RuntimeException("Ce prêt n'est pas en cours");
        }
        // Vérifier qu'il n'a pas déjà été prolongé
        RegleAdherentDTO regle = regleAdherentService.getReglesByType(pret.getAdherent().getTypeAdherent());
        if (pret.getNombreProlongations() >= regle.getNombreProlongationsMax()) {
            throw new RuntimeException("Ce prêt a déjà été prolongé au maximum");
        }
        // Vérifier la nouvelle date
        LocalDate nouvelleDateFin = LocalDate.parse(nouvelleDateFinStr);
        if (!nouvelleDateFin.isAfter(LocalDate.now())) {
            throw new RuntimeException("La nouvelle date de rendu doit être postérieure à aujourd'hui");
        }
        if (!nouvelleDateFin.isAfter(pret.getDateFinPrevue())) {
            throw new RuntimeException("La nouvelle date de rendu doit être postérieure à la date de fin prévue actuelle");
        }
        // Enregistrer la demande (ici, on peut utiliser un champ statut ou une table dédiée)
        pret.setStatut("prolongation_en_attente");
        pret.setDateFinPrevue(nouvelleDateFin); // On peut aussi stocker la date demandée dans un champ séparé si besoin
        pretRepository.save(pret);
    }
    
    // Validation des données de base
    private void validatePretData(PretDTO pretDTO) {
        if (pretDTO.getDateDebut() == null) {
            throw new RuntimeException("La date de début est obligatoire");
        }
        
        if (pretDTO.getDateFinPrevue() == null) {
            throw new RuntimeException("La date de fin prévue est obligatoire");
        }
        
        if (pretDTO.getDateFinPrevue().isBefore(pretDTO.getDateDebut())) {
            throw new RuntimeException("La date de fin prévue doit être postérieure à la date de début");
        }
        
        if (pretDTO.getTypePret() == null || (!"domicile".equals(pretDTO.getTypePret()) && !"sur_lieu".equals(pretDTO.getTypePret()))) {
            throw new RuntimeException("Le type de prêt doit être 'domicile' ou 'sur_lieu'");
        }
    }
    
    // Validation des règles métier
    private void validatePretRules(Adherent adherent, Exemplaire exemplaire, PretDTO pretDTO) {
        // Vérifier que l'adhérent est actif
        if (!"actif".equals(adherent.getStatut())) {
            throw new RuntimeException("L'adhérent n'est pas actif");
        }
        
        // Vérifier le quota de l'adhérent
        if (adherent.getQuotaActuel() >= adherent.getQuotaMaximum()) {
            throw new RuntimeException("L'adhérent a atteint son quota maximum d'emprunts");
        }
        
        // Vérifier que l'exemplaire est disponible
        if (!"disponible".equals(exemplaire.getStatut())) {
            throw new RuntimeException("L'exemplaire n'est pas disponible");
        }
        
        // Vérifier qu'il n'y a pas de prêt en cours pour cet exemplaire
        Long pretsEnCours = pretRepository.countPretsEnCoursByExemplaire(exemplaire.getId());
        if (pretsEnCours > 0) {
            throw new RuntimeException("L'exemplaire est déjà emprunté");
        }
    }
    
    // Convertir un Pret en PretDTO
    private PretDTO convertToDTO(Pret pret) {
        PretDTO dto = new PretDTO();
        dto.setId(pret.getId());
        dto.setAdherentId(pret.getAdherent().getId());
        dto.setExemplaireId(pret.getExemplaire().getId());
        dto.setDateDebut(pret.getDateDebut());
        dto.setDateFinPrevue(pret.getDateFinPrevue());
        dto.setDateRetourEffective(pret.getDateRetourEffective());
        dto.setTypePret(pret.getTypePret());
        dto.setStatut(pret.getStatut());
        dto.setNombreProlongations(pret.getNombreProlongations());
        dto.setAmende(pret.getAmende());
        dto.setNotes(pret.getNotes());
        
        // Informations complémentaires
        dto.setAdherentNom(pret.getAdherent().getNom());
        dto.setAdherentPrenom(pret.getAdherent().getPrenom());
        dto.setExemplaireCodeBarre(pret.getExemplaire().getCodeBarre());
        dto.setLivreTitre(pret.getExemplaire().getLivre().getTitre());
        dto.setLivreAuteur(pret.getExemplaire().getLivre().getAuteur());
        
        return dto;
    }
} 