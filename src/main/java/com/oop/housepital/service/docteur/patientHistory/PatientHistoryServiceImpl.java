package com.oop.housepital.service.docteur.patientHistory;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Patient;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;

public class PatientHistoryServiceImpl implements IPatientHistoryService {

    private final IConsultationRepo consultationRepo;

    public PatientHistoryServiceImpl() {
        this.consultationRepo = new ConsultationRepoImpl();
    }

    public PatientHistoryServiceImpl(IConsultationRepo consultationRepo) {
        this.consultationRepo = consultationRepo;
    }

    @Override
    public List<Patient> getMyPatients(Long docteurId) {
        return consultationRepo.findByDocteur(docteurId)
                .stream()
                .map(Consultation::getPatient)
                .distinct()
                .collect(Collectors.toList());
    }

    @Override
    public List<Consultation> getPatientMedicalHistory(Long patientId, Long docteurId) {
        return consultationRepo.findByPatient(patientId)
                .stream()
                .filter(c -> c.getDocteur().getIdPersonne().equals(docteurId))
                .sorted(Comparator.comparing(Consultation::getDate).reversed())
                .collect(Collectors.toList());
    }
}

