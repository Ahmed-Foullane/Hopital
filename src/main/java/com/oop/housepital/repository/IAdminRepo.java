package com.oop.housepital.repository;

import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Admin;
import com.oop.housepital.entities.enume.Role;

public interface IAdminRepo {
    Optional<Admin> findById(Long idAdmin);
    Optional<Admin> findByEmail(String email);
    List<Admin> findAll();
    List<Admin> searchByNom(String nom);
    boolean updatePassword(Long idAdmin, String newPassword);
}

