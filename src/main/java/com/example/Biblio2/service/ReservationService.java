package com.example.Biblio2.service;

import com.example.Biblio2.model.Reservation;
import com.example.Biblio2.model.ReservationStatut;
import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.model.Livre;
import com.example.Biblio2.repository.ReservationRepository;
import com.example.Biblio2.repository.ReservationStatutRepository;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.repository.LivreRepository;
import com.example.Biblio2.repository.PenaliteHistoriqueRepository;
import com.example.Biblio2.repository.QuotaRepository;
import com.example.Biblio2.service.PretService;
import com.example.Biblio2.service.NotificationService;
import com.example.Biblio2.model.Exemplaire;
import com.example.Biblio2.model.Pret;
import com.example.Biblio2.dto.PretDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReservationService {
    @Autowired
    private ReservationRepository reservationRepository;
    @Autowired
    private ReservationStatutRepository reservationStatutRepository;
    @Autowired
    private AdherentRepository adherentRepository;
    @Autowired
    private LivreRepository livreRepository;
    @Autowired
    private PretService pretService;
    @Autowired
    private NotificationService notificationService;
    @Autowired
    private PenaliteHistoriqueRepository penaliteHistoriqueRepository;
    @Autowired
    private QuotaRepository quotaRepository;

    public Reservation creerReservation(Long adherentId, Long livreId) {
        Optional<Adherent> adherentOpt = adherentRepository.findById(adherentId);
        Optional<Livre> livreOpt = livreRepository.findById(livreId);
        if (adherentOpt.isEmpty() || livreOpt.isEmpty()) {
            throw new RuntimeException("Adhérent ou livre introuvable");
        }
        Adherent adherent = adherentOpt.get();
        if (!"actif".equals(adherent.getStatut())) {
            throw new RuntimeException("Adhérent inactif");
        }
        // Blocage si pénalité active
        if (penaliteHistoriqueRepository.existsByAdherentIdAndStatut(adherent.getNumeroAdherent(), "active")) {
            throw new RuntimeException("Cet adhérent a une pénalité active et ne peut pas réserver.");
        }
        // Blocage si quota de réservations atteint
        int nbReservations = reservationRepository.findByAdherentId(adherentId).size();
        int quotaReservations = quotaRepository.findByAdherentId(adherent.getNumeroAdherent()).getReservationLivres();
        if (nbReservations >= quotaReservations) {
            throw new RuntimeException("Quota de réservations atteint.");
        }
        Reservation reservation = new Reservation();
        reservation.setAdherent(adherent);
        reservation.setLivre(livreOpt.get());
        reservation.setDateReservation(LocalDate.now());
        reservation.setStatut("en_attente");
        Reservation saved = reservationRepository.save(reservation);
        ReservationStatut statut = new ReservationStatut();
        statut.setReservation(saved);
        statut.setStatut("en_attente");
        reservationStatutRepository.save(statut);
        return saved;
    }

    public List<Reservation> getReservationsByAdherent(Long adherentId) {
        return reservationRepository.findByAdherentId(adherentId);
    }

    public List<Reservation> getReservationsByStatut(String statut) {
        return reservationRepository.findByStatut(statut);
    }

    public void validerReservation(Long reservationId) {
        Optional<Reservation> opt = reservationRepository.findById(reservationId);
        if (opt.isEmpty()) throw new RuntimeException("Réservation non trouvée");
        Reservation reservation = opt.get();
        reservation.setStatut("validee");
        reservation.setDateValidation(LocalDate.now());
        reservationRepository.save(reservation);
        ReservationStatut statut = new ReservationStatut();
        statut.setReservation(reservation);
        statut.setStatut("validee");
        reservationStatutRepository.save(statut);
        // Créer le prêt associé
        // Chercher un exemplaire disponible du livre
        List<Exemplaire> exemplaires = reservation.getLivre().getExemplaires();
        Exemplaire exemplaireDispo = exemplaires.stream().filter(e -> "disponible".equals(e.getStatut())).findFirst().orElse(null);
        if (exemplaireDispo == null) {
            throw new RuntimeException("Aucun exemplaire disponible pour ce livre");
        }
        PretDTO pretDTO = new PretDTO();
        pretDTO.setAdherentId(reservation.getAdherent().getId());
        pretDTO.setExemplaireId(exemplaireDispo.getId());
        pretDTO.setDateDebut(LocalDate.now());
        pretDTO.setDateFinPrevue(LocalDate.now().plusDays(21)); // ou selon règle
        pretDTO.setTypePret("domicile");
        pretDTO.setNotes("Prêt issu de la réservation n°" + reservation.getId());
        Pret pret = pretService.createPretFromReservation(pretDTO, reservation);
        // Notification
        notificationService.envoyerNotification(reservation.getAdherent().getEmail(), "Votre réservation a été validée et le prêt est créé.");
    }

    public void annulerReservation(Long reservationId, String motif) {
        Optional<Reservation> opt = reservationRepository.findById(reservationId);
        if (opt.isEmpty()) throw new RuntimeException("Réservation non trouvée");
        Reservation reservation = opt.get();
        reservation.setStatut("annulee");
        reservation.setMotifAnnulation(motif);
        reservation.setDateAnnulation(LocalDate.now());
        reservationRepository.save(reservation);
        ReservationStatut statut = new ReservationStatut();
        statut.setReservation(reservation);
        statut.setStatut("annulee");
        statut.setMotif(motif);
        reservationStatutRepository.save(statut);
        // Notification
        notificationService.envoyerNotification(reservation.getAdherent().getEmail(), "Votre réservation a été annulée. Motif : " + motif);
    }
} 