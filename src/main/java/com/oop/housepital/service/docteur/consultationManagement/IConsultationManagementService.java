package com.oop.housepital.service.docteur.consultationManagement;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;

public interface IConsultationManagementService {
    Consultation performConsultation(Long consultationId, String compteRendu);
    Consultation updateConsultationStatus(Long consultationId, ConsultationStatus status);
}

