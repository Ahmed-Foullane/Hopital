package com.oop.housepital.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Salle;

public interface ISallRepo {
    Optional<Salle> findById(int idSalle);
    List<Salle> findAll();
    List<Salle> findByDepartement(int idDepartement);
    List<Salle> findAvailableSalles(LocalDateTime creneaux);
    Optional<Salle> findByNom(String nomSalle);
    List<Salle> findByCapaciteMinimum(int capaciteMin);
    List<Salle> findByCapaciteMaximum(int capaciteMax);
}
