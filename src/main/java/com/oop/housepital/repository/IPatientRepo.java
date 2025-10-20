package com.oop.housepital.repository;

import com.oop.housepital.entities.Patient;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IPatientRepo {
    Optional<Patient> findById(Long idPatient);

    List<Patient> findAll();


    List<Patient> findPatientsByConsultationDate(LocalDate date);

    Optional<Patient> findPatientWithConsultations(int idPatient);

    List<Patient> searchByNom(String nom);
}
