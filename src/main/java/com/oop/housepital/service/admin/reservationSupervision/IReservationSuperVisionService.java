package com.oop.housepital.service.admin.reservationSupervision;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;

import java.time.LocalDate;
import java.util.List;

public interface IReservationSuperVisionService {
    List<Consultation> getAllReservations();
    List<Consultation> getReservationsByStatut(ConsultationStatus statut);
    List<Consultation> getReservationsByDate(LocalDate date);
    List<Consultation> getReservationsByPeriode(LocalDate debut, LocalDate fin);
    List<Consultation> getReservationsEnAttente();
    List<Consultation> getReservationsByDocteur(Long idDocteur);
    List<Consultation> getReservationsByPatient(Long idPatient);
    long countReservationsEnAttente();
}
