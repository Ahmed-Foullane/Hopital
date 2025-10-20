package com.oop.housepital.repository.impl;

import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Departement;
import com.oop.housepital.repository.IDepartementRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DepartementRepoImpl implements IDepartementRepo {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("hopitalPU");
    @Override
    public Optional<Departement> findById(Long idDepartement) {
        EntityManager em = emf.createEntityManager();
        try {
            Optional<Departement> departement = Optional.ofNullable(em.find(Departement.class, idDepartement));
            if (departement.isPresent()){
                return departement;
            }else {
                throw new Exception("departement id not found");
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Departement> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT d FROM Departement d", Departement.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Optional<Departement> findByNom(String nom) {
        try (EntityManager em = emf.createEntityManager()) {
            Departement departement = em.createQuery("SELECT d FROM Departement d WHERE d.nom = :nom", Departement.class)
                    .setParameter("nom", nom)
                    .getSingleResult();
            return Optional.ofNullable(departement);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Departement> findDepartementWithDocteurs() {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT d FROM Departement d LEFT JOIN FETCH d.docteurs";
            return em.createQuery(jpql, Departement.class)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Departement> searchDepartements(String keyword) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT d FROM Departement d WHERE d.nom LIKE :keyword", Departement.class)
                    .setParameter("keyword", "%" + keyword + "%")
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


}
