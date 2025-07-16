package com.example.Biblio2.service;

import com.example.Biblio2.dto.PretDTO;
import com.example.Biblio2.model.Pret;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.model.Exemplaire;
import com.example.Biblio2.model.Reservation;
import com.example.Biblio2.repository.PretRepository;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.repository.ExemplaireRepository;
import com.example.Biblio2.repository.PenaliteHistoriqueRepository;
import com.example.Biblio2.repository.JourFerieRepository;
import com.example.Biblio2.repository.AbonnementRepository;
import com.example.Biblio2.repository.QuotaRepository;
import com.example.Biblio2.model.PenaliteHistorique;
import com.example.Biblio2.model.JourFerie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
    private PenaliteHistoriqueRepository penaliteHistoriqueRepository;
    @Autowired
    private JourFerieRepository jourFerieRepository;
    @Autowired
    private AbonnementRepository abonnementRepository;
    @Autowired
    private QuotaRepository quotaRepository;

    public Pret createPretFromReservation(PretDTO pretDTO, Reservation reservation) {
        // Blocage si pénalité active
        String adherentNum = reservation.getAdherent().getNumeroAdherent();
        if (penaliteHistoriqueRepository.existsByAdherentIdAndStatut(adherentNum, "active")) {
            throw new RuntimeException("Cet adhérent a une pénalité active et ne peut pas emprunter.");
        }
        // Blocage si pas d'abonnement valide
        if (!abonnementRepository.existsByAdherentIdAndDateFinGreaterThanEqualAndValiditeAbonnement(
                adherentNum, java.time.LocalDate.now(), "OK")) {
            throw new RuntimeException("Cet adhérent n'a pas d'abonnement valide et ne peut pas emprunter.");
        }
        // Blocage si quota de livres empruntés atteint
        long nbPretsEnCours = pretRepository.countByAdherent_NumeroAdherentAndStatut(adherentNum, "en_cours");
        int quotaLivres = quotaRepository.findByAdherentId(adherentNum).getLivresEmpruntes();
        if (nbPretsEnCours >= quotaLivres) {
            throw new RuntimeException("Quota de livres empruntés atteint.");
        }
        Pret pret = new Pret();
        pret.setAdherent(reservation.getAdherent());
        pret.setExemplaire(exemplaireRepository.findById(pretDTO.getExemplaireId()).orElseThrow(() -> new RuntimeException("Exemplaire non trouvé")));
        pret.setDateDebut(pretDTO.getDateDebut());
        // Appliquer la durée de prêt selon le quota
        int joursPret = quotaRepository.findByAdherentId(adherentNum).getJoursPret();
        pret.setDateFinPrevue(pretDTO.getDateDebut().plusDays(joursPret));
        pret.setTypePret(pretDTO.getTypePret());
        pret.setStatut("en_cours");
        pret.setNombreProlongations(0);
        pret.setAmende(0.0);
        pret.setNotes(pretDTO.getNotes());
        pret.setReservation(reservation);
        return pretRepository.save(pret);
    }

    public List<Pret> getPretsByAdherent(Long adherentId) {
        return pretRepository.findByAdherentId(adherentId);
    }

    public Optional<Pret> getPretById(Long id) {
        return pretRepository.findById(id);
    }

    /**
     * Traite le retour d'un prêt, applique une pénalité si retard (hors jours fériés)
     */
    public void traiterRetourPret(Long pretId, LocalDate dateRetourEffective) {
        Pret pret = pretRepository.findById(pretId)
                .orElseThrow(() -> new RuntimeException("Prêt non trouvé"));
        pret.setDateRetourEffective(dateRetourEffective);
        pret.setStatut("retourne");
        pretRepository.save(pret);

        LocalDate dateFinPrevue = pret.getDateFinPrevue();
        if (dateRetourEffective != null && dateRetourEffective.isAfter(dateFinPrevue)) {
            // Calcul du nombre de jours de retard hors jours fériés
            List<LocalDate> joursFeries = jourFerieRepository.findAll().stream()
                    .map(JourFerie::getDateFerie).collect(Collectors.toList());
            int joursRetard = 0;
            LocalDate d = dateFinPrevue.plusDays(1);
            while (!d.isAfter(dateRetourEffective)) {
                if (!(d.getDayOfWeek().getValue() == 7 || joursFeries.contains(d))) { // 7 = Sunday
                    joursRetard++;
                }
                d = d.plusDays(1);
            }
            if (joursRetard > 0) {
                // Récupérer le type d'adhérent et la durée de pénalité
                Adherent adherent = pret.getAdherent();
                String typeAdherent = adherent.getTypeAdherent();
                // On suppose que la table penalites est accessible via une requête native ou un service
                // Ici, on met 10 jours par défaut pour les étudiants, 9 pour enseignants, 8 pour professionnels
                int nbJoursPenalite = switch (typeAdherent) {
                    case "etudiant" -> 10;
                    case "enseignant" -> 9;
                    case "professionnel" -> 8;
                    default -> 10;
                };
                // Créer la pénalité
                PenaliteHistorique penalite = new PenaliteHistorique();
                penalite.setAdherentId(adherent.getNumeroAdherent());
                penalite.setDateDebut(dateRetourEffective);
                penalite.setDateFin(dateRetourEffective.plusDays(nbJoursPenalite));
                penalite.setPretId(pret.getId());
                penalite.setStatut("active");
                penaliteHistoriqueRepository.save(penalite);
            }
        }
    }

    /**
     * Prolonge un prêt si le quota de prolongements n'est pas dépassé
     */
    public void prolongerPret(Long pretId) {
        Pret pret = pretRepository.findById(pretId)
                .orElseThrow(() -> new RuntimeException("Prêt non trouvé"));
        String adherentNum = pret.getAdherent().getNumeroAdherent();
        int quotaProlongements = quotaRepository.findByAdherentId(adherentNum).getProlongementPret();
        if (pret.getNombreProlongations() >= quotaProlongements) {
            throw new RuntimeException("Quota de prolongements atteint pour ce prêt.");
        }
        pret.setNombreProlongations(pret.getNombreProlongations() + 1);
        // Décale la date de fin prévue selon la durée de prêt du quota
        int joursPret = quotaRepository.findByAdherentId(adherentNum).getJoursPret();
        pret.setDateFinPrevue(pret.getDateFinPrevue().plusDays(joursPret));
        pretRepository.save(pret);
    }
} 