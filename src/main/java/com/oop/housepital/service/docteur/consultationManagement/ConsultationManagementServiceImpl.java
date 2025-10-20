package com.oop.housepital.service.docteur.consultationManagement;

import com.oop.housepital.DAO.IConsultationDao;
import com.oop.housepital.DAO.impl.ConsultationDaoImpl;
import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;

public class ConsultationManagementServiceImpl implements IConsultationManagementService {

    private final IConsultationDao consultationDao;
    private final IConsultationRepo consultationRepo;

    public ConsultationManagementServiceImpl() {
        this.consultationDao = new ConsultationDaoImpl();
        this.consultationRepo = new ConsultationRepoImpl();
    }

    public ConsultationManagementServiceImpl(IConsultationDao consultationDao, IConsultationRepo consultationRepo) {
        this.consultationDao = consultationDao;
        this.consultationRepo = consultationRepo;
    }

    @Override
    public Consultation performConsultation(Long consultationId, String compteRendu) {
        Consultation consultation = consultationRepo.findById(consultationId).orElse(null);
        if (consultation != null) {
            consultation.setCompteRendu(compteRendu);
            consultation.setStatut(ConsultationStatus.TERMINEE);
            consultationDao.update(consultation);
        }
        
        return consultation;
    }

    @Override
    public Consultation updateConsultationStatus(Long consultationId, ConsultationStatus status) {
        Consultation consultation = consultationRepo.findById(consultationId).orElse(null);
        
        if (consultation != null) {
            consultation.setStatut(status);
            consultationDao.update(consultation);
        }
        
        return consultation;
    }
}

