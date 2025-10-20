package com.oop.housepital.service.admin.globalStatistiques;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Departement;
import com.oop.housepital.entities.Docteur;
import com.oop.housepital.entities.Salle;
import com.oop.housepital.entities.enume.ConsultationStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface IGlobalStatistiquesService {

    List<Consultation> rechercherConsultations(String keyword);
    List<Consultation> filtrerConsultations(
            ConsultationStatus statut,
            LocalDate dateDebut,
            LocalDate dateFin,
            Long idDepartement,
            Long idDocteur
    );

    long countTotalPatients();
    long countTotalConsultations();
    long countConsultationsByStatut(ConsultationStatus statut);


}
