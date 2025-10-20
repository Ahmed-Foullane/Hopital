package com.oop.housepital.service.admin.manageConsultations;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface IManageConsultationService {
    void annulerConsultation(Long idConsultation, String motif);
    void validerReservation(Long idConsultation);
    Consultation getDetailsConsultation(Long idConsultation);

    List<Consultation> getAllConsultations();
    List<Consultation> getConsultationsByStatut(ConsultationStatus statut);

}
