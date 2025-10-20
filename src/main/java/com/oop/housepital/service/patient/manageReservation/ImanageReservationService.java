package com.oop.housepital.service.patient.manageReservation;

import com.oop.housepital.entities.Consultation;

import java.time.LocalDateTime;
import java.util.List;

public interface ImanageReservationService {
    List<Consultation> createReservation(Long patientId, LocalDateTime date, Long departementId);
}
