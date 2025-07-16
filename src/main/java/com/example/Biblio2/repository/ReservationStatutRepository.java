package com.example.Biblio2.repository;

import com.example.Biblio2.model.ReservationStatut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationStatutRepository extends JpaRepository<ReservationStatut, Long> {
    List<ReservationStatut> findByReservationId(Long reservationId);
} 