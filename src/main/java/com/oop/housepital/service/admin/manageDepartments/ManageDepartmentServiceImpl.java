package com.oop.housepital.service.admin.manageDepartments;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import com.oop.housepital.DAO.IDepartementDao;
import com.oop.housepital.DAO.impl.DepartementDaoImpl;
import com.oop.housepital.entities.Departement;
import com.oop.housepital.repository.IDepartementRepo;
import com.oop.housepital.repository.impl.DepartementRepoImpl;

public class ManageDepartmentServiceImpl implements IManageDepartmentService {
    private final IDepartementRepo departementRepo;
    private final IDepartementDao departementDao;

    public ManageDepartmentServiceImpl() {
        this.departementRepo = new DepartementRepoImpl();
        this.departementDao = new DepartementDaoImpl();
    }

    public ManageDepartmentServiceImpl(IDepartementRepo departementRepo, IDepartementDao departementDao) {
        this.departementDao = departementDao;
        this.departementRepo = departementRepo;
    }

    @Override
    public List<Departement> getAllDepartements() {
        return departementRepo.findAll();
    }

    @Override
    public Departement createDepartement(Departement departement) {

        // check if there's department with this name
        Optional<Departement> existing = departementRepo.findByNom(departement.getNom());
        if (existing.isPresent()) {
            throw new IllegalStateException("a department already exists with this name");
        }
        departementDao.save(departement);
        return departement;
    }

    @Override
    public Departement updateDepartement(Departement departement) {

        // check if department already exist with this name
        Optional<Departement> duplicatDepartment = departementRepo.findByNom(departement.getNom());
        if (duplicatDepartment.isPresent()){
            if (!Objects.equals(duplicatDepartment.get().getIdDepartement(), departement.getIdDepartement())){
                throw new IllegalStateException("there's already department with this name");
            }
        }
        departementDao.update(departement);
        return departement;
    }

    @Override
    public void deleteDepartement(Long id) {
        Optional<Departement> departementOpt = departementRepo.findById(id);
        if (!departementOpt.isPresent()) {
            throw new RuntimeException("there's no department with this id: " + id);
        }
        Departement departement = departementOpt.get();
        // check if department has doctors
        if (departement.getDocteurs() != null && !departement.getDocteurs().isEmpty()) {
            throw new IllegalStateException("impossible to delete department that has doctors");
        }
        departementDao.remove(id);
    }

    @Override
    public Departement getDepartementByNom(String nom) {
        return departementRepo.findByNom(nom)
                .orElseThrow(() -> new RuntimeException("there's no department with this name " + nom));
    }

    @Override
    public long countDepartements() {
        return departementRepo.findAll().size();
    }
}