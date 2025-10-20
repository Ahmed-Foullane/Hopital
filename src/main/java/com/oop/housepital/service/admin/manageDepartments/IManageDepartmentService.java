package com.oop.housepital.service.admin.manageDepartments;

import com.oop.housepital.entities.Departement;

import java.util.List;

public interface IManageDepartmentService {
    List<Departement> getAllDepartements();
    Departement createDepartement(Departement departement);
    Departement updateDepartement(Departement departement) throws Exception;
    void deleteDepartement(Long id);
    Departement getDepartementByNom(String nom);
    long countDepartements();
}
