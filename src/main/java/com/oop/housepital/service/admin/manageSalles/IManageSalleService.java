package com.oop.housepital.service.admin.manageSalles;

import com.oop.housepital.entities.Salle;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface IManageSalleService {
    List<Salle> getAllSalles();
    void createSalle(Salle salle);
    void updateSalle(Salle salle);
    void deleteSalle(Long id);
    Optional<Salle> getSalleByNom(String nomSalle);
    long countSalles();
}
