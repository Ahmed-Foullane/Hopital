package com.oop.housepital.service.patient.consultation;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;

public class ConsultationServiceImpl implements IConsultationService {

    private final IConsultationRepo consultationRepo;

    public ConsultationServiceImpl() {
        this.consultationRepo = new ConsultationRepoImpl();
    }

    public ConsultationServiceImpl(IConsultationRepo consultationRepo) {
        this.consultationRepo = consultationRepo;
    }

    @Override
    public List<Consultation> getConsultationHistory(Long patientId) {
        return consultationRepo.findByPatient(patientId)
                .stream()
                .filter(c -> c.getStatut() == ConsultationStatus.TERMINEE || 
                           c.getStatut() == ConsultationStatus.ANNULEE)
                .sorted(Comparator.comparing(Consultation::getDate).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public Consultation getConsultationReport(Long consultationId) {
        return consultationRepo.findById(consultationId).orElse(null);
    }


}
