package com.oop.housepital.repository.impl;

import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Admin;
import com.oop.housepital.entities.enume.Role;
import com.oop.housepital.repository.IAdminRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class AdminRepoImpl implements IAdminRepo {

    EntityManagerFactory emf;

    public AdminRepoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }

    @Override
    public Optional<Admin> findById(Long idAdmin) {
        EntityManager em = emf.createEntityManager();
        try {
            Optional<Admin> admin = Optional.ofNullable(em.find(Admin.class, idAdmin));
            if (admin.isPresent()){
                return admin;
            }else {
                throw new Exception("admin id not exist");
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Optional<Admin> findByEmail(String email) {
        try (EntityManager em = emf.createEntityManager()) {
            Admin admin = em.createQuery("SELECT a FROM Admin a WHERE a.email = :email", Admin.class)
                    .setParameter("email", email)
                    .getSingleResult();
            return Optional.ofNullable(admin);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Admin> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT a FROM Admin a", Admin.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Admin> searchByNom(String nom) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT a FROM Admin a WHERE a.nom LIKE :nom", Admin.class)
                    .setParameter("nom", "%" + nom + "%")
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    @Override
    public boolean updatePassword(Long idAdmin, String newPassword) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Admin admin = em.find(Admin.class, idAdmin);
            if (admin == null) {
                return false;
            }
            admin.setMotDePasse(newPassword);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

