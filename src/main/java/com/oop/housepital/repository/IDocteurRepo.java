package com.oop.housepital.repository;

import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Docteur;

public interface IDocteurRepo {

    Optional<Docteur> findById(Long idDocteur);
    List<Docteur> findAll();
    List<Docteur> findBySpecialite(String specialite);
    List<Docteur> findByDepartement(Long idDepartement);
    Optional<Docteur> findDocteurWithPlanning(Long idDocteur);
    List<Docteur> findAvailableDocteurs(String specialite);

}
