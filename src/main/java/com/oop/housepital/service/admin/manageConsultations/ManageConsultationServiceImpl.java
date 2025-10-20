package com.oop.housepital.service.admin.manageConsultations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.oop.housepital.DAO.IConsultationDao;
import com.oop.housepital.DAO.impl.ConsultationDaoImpl;
import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Salle;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;

public class ManageConsultationServiceImpl implements IManageConsultationService {

    private IConsultationRepo consultationRepo;
    private IConsultationDao consultationDao;

    public ManageConsultationServiceImpl(){
        this.consultationDao = new ConsultationDaoImpl();
        this.consultationRepo = new ConsultationRepoImpl();
    }

    public ManageConsultationServiceImpl(IConsultationRepo consultationRepo, IConsultationDao consultationDao){
        this.consultationDao = consultationDao;
        this.consultationRepo = consultationRepo;
    }
    @Override
    public void annulerConsultation(Long idConsultation, String motif) {

        Optional<Consultation> consultationOpt = consultationRepo.findById(idConsultation);
        if (!consultationOpt.isPresent()) {
            throw new RuntimeException("consultation id not found: " + idConsultation);
        }
        Consultation consultation = consultationOpt.get();
        consultation.setStatut(ConsultationStatus.ANNULEE);
        String compteRenduActuel = consultation.getCompteRendu() != null ? consultation.getCompteRendu() : "";
        consultation.setCompteRendu(compteRenduActuel + "\n[ANNULATION] " + motif);
        consultationDao.update(consultation);
    }

    @Override
    public void validerReservation(Long idConsultation) {

        Optional<Consultation> consultationOpt = consultationRepo.findById(idConsultation);
        if (!consultationOpt.isPresent()) {
            throw new RuntimeException("consultation id not found: " + idConsultation);
        }

        Consultation consultation = consultationOpt.get();

        if (consultation.getStatut() != ConsultationStatus.RESERVEE) {
            throw new IllegalStateException("only reserved consultation that can be valid");
        }

        consultation.setStatut(ConsultationStatus.VALIDEE);
        consultationDao.update(consultation);
    }

    @Override
    public Consultation getDetailsConsultation(Long idConsultation) {

        return consultationRepo.findById(idConsultation)
                .orElseThrow(() -> new RuntimeException("Consultation id not found: " + idConsultation));
    }

    @Override
    public List<Consultation> getAllConsultations() {
        return consultationRepo.findAll();
    }

    @Override
    public List<Consultation> getConsultationsByStatut(ConsultationStatus statut) {
        return consultationRepo.findAll().stream()
                .filter(c -> c.getStatut() == statut)
                .collect(Collectors.toList());
    }

}
