package com.oop.housepital.DAO;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Patient;

public interface IPatientDao {
    void save(Patient patient );
    void update(Patient patient);
    void remove(Long id);
}
