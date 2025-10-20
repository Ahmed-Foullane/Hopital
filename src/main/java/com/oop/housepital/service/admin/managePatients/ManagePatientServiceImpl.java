package com.oop.housepital.service.admin.managePatients;

import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Patient;
import com.oop.housepital.repository.impl.PatientRepoImpl;

public class ManagePatientServiceImpl implements IManagePatientService{

    private final PatientRepoImpl patientRepo;
    public ManagePatientServiceImpl(PatientRepoImpl patientRepo){
        this.patientRepo = patientRepo;
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    @Override
    public Optional<Patient> getPatientById(Long id) {
        return patientRepo.findById(id);
    }

    @Override
    public long countPatients() {
        return patientRepo.findAll().size();
    }

}
