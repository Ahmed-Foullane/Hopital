package com.oop.housepital.service.admin.managePatients;

import com.oop.housepital.entities.Patient;

import java.util.List;
import java.util.Optional;

public interface IManagePatientService {
    List<Patient> getAllPatients();
    Optional<Patient> getPatientById(Long id);
    long countPatients();
}
