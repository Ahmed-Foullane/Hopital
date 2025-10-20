package com.oop.housepital.service.docteur.patientHistory;

import java.util.List;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Patient;

public interface IPatientHistoryService {
    List<Patient> getMyPatients(Long docteurId);
    List<Consultation> getPatientMedicalHistory(Long patientId, Long docteurId);
}

