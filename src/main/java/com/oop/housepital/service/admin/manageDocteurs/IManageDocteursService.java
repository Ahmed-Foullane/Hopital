package com.oop.housepital.service.admin.manageDocteurs;

import com.oop.housepital.entities.Docteur;

import java.util.List;

public interface IManageDocteursService {
    List<Docteur> getAllDocteurs();
    Docteur createDocteur(Docteur docteur);
    Docteur updateDocteur(Docteur docteur);
    void deleteDocteur(Long id);
    List<Docteur> getDocteursByDepartement(Long idDepartement);
    List<Docteur> getDocteursBySpecialite(String specialite);
    Docteur rattacherDocteurADepartement(Long idDocteur, Long idDepartement);
    long countDocteurs();
    long countDocteursByDepartement(Long idDepartement);
}
