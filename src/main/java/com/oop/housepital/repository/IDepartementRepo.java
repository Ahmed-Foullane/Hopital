package com.oop.housepital.repository;

import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Departement;

public interface IDepartementRepo {

    Optional<Departement> findById(Long idDepartement);

    List<Departement> findAll();

    Optional<Departement> findByNom(String nom);

    List<Departement> findDepartementWithDocteurs();

    List<Departement> searchDepartements(String keyword);

}
