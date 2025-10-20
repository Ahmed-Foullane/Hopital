package com.oop.housepital.service.patient.consultation;

import java.util.List;

import com.oop.housepital.entities.Consultation;

public interface IConsultationService {
    List<Consultation> getConsultationHistory(Long patientId);
    Consultation getConsultationReport(Long consultationId);
}
