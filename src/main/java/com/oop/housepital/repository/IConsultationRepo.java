package com.oop.housepital.repository;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IConsultationRepo {
    Optional<Consultation> findById(Long idConsultation);

    List<Consultation> findAll();

    List<Consultation> findByPatient(Long idPatient);

    List<Consultation> findByDocteur(Long idDocteur);

    List<Consultation> findByDate(LocalDate date);

    List<Consultation> findByStatut(ConsultationStatus statut);

    boolean updateStatut(Long idConsultation, String newStatut);

    List<Consultation> findUpcomingConsultations(Long idPatient);
}
