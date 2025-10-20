package com.oop.housepital.service.docteur.reservationManagement;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.oop.housepital.DAO.IConsultationDao;
import com.oop.housepital.DAO.impl.ConsultationDaoImpl;
import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;

public class ReservationManagementServiceImpl implements IReservationManagementService {

    private final IConsultationDao consultationDao;
    private final IConsultationRepo consultationRepo;

    public ReservationManagementServiceImpl() {
        this.consultationDao = new ConsultationDaoImpl();
        this.consultationRepo = new ConsultationRepoImpl();
    }

    public ReservationManagementServiceImpl(IConsultationDao consultationDao, IConsultationRepo consultationRepo) {
        this.consultationDao = consultationDao;
        this.consultationRepo = consultationRepo;
    }

    @Override
    public List<Consultation> viewReservations(Long docteurId) {
        return consultationRepo.findByDocteur(docteurId)
                .stream()
                .filter(c -> c.getStatut() == ConsultationStatus.RESERVEE)
                .sorted(Comparator.comparing(Consultation::getDate))
                .collect(Collectors.toList());
    }

    @Override
    public Consultation validateReservation(Long consultationId) {
        Consultation consultation = consultationRepo.findById(consultationId).orElse(null);
        
        if (consultation != null) {
            consultation.setStatut(ConsultationStatus.VALIDEE);
            consultationDao.update(consultation);
        }
        
        return consultation;
    }

    @Override
    public Consultation refuseReservation(Long consultationId) {
        Consultation consultation = consultationRepo.findById(consultationId).orElse(null);
        
        if (consultation != null) {
            consultation.setStatut(ConsultationStatus.ANNULEE);
            consultationDao.update(consultation);
        }
        
        return consultation;
    }
}

