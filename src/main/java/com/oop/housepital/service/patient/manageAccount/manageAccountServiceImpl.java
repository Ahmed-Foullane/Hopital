package com.oop.housepital.service.patient.manageAccount;

import com.oop.housepital.DAO.IPatientDao;
import com.oop.housepital.DAO.impl.PatientDaoImpl;
import com.oop.housepital.entities.Patient;
import com.oop.housepital.entities.enume.Role;
import com.oop.housepital.repository.IPatientRepo;
import com.oop.housepital.repository.impl.PatientRepoImpl;

public class manageAccountServiceImpl implements ImanageAccountService {

    private final IPatientDao patientDao;
    private final IPatientRepo patientRepo;

    public manageAccountServiceImpl() {
        this.patientDao = new PatientDaoImpl();
        this.patientRepo = new PatientRepoImpl();
    }

    public manageAccountServiceImpl(IPatientDao patientDao, IPatientRepo patientRepo) {
        this.patientDao = patientDao;
        this.patientRepo = patientRepo;
    }

    @Override
    public Patient createAccount(Patient patient) {
        patient.setRole(Role.PATIENT);
        
        patientDao.save(patient);
        
        return patient;
    }

    @Override
    public Patient updateAccount(Patient patient) {
        patientDao.update(patient);
        
        return patient;
    }

    @Override
    public Patient displayAccount(Long patientId) {
        return patientRepo.findById(patientId).orElse(null);
    }
}
