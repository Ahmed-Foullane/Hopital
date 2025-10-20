package com.oop.housepital.repository.impl;

import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Docteur;
import com.oop.housepital.repository.IDocteurRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DocteurRepoImpl implements IDocteurRepo {
    
    EntityManagerFactory emf;

    public DocteurRepoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }

    @Override
    public Optional<Docteur> findById(Long idDocteur) {
        EntityManager em = emf.createEntityManager();
        try {
            Optional<Docteur> docteur = Optional.ofNullable(em.find(Docteur.class, idDocteur));
            if (docteur.isPresent()){
                return docteur;
            }else {
                throw new Exception("docteur id not exist");
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Docteur> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT d FROM Docteur d", Docteur.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Docteur> findBySpecialite(String specialite) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT d FROM Docteur d WHERE d.specialite = :specialite", Docteur.class)
                    .setParameter("specialite", specialite)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Docteur> findByDepartement(Long idDepartement) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT d FROM Docteur d WHERE d.departement.idDepartement = :idDepartement", Docteur.class)
                    .setParameter("idDepartement", idDepartement)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Optional<Docteur> findDocteurWithPlanning(Long idDocteur) {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT d FROM Docteur d LEFT JOIN FETCH d.consultations WHERE d.idPersonne = :idDocteur";
            Docteur docteur = em.createQuery(jpql, Docteur.class)
                    .setParameter("idDocteur", idDocteur)
                    .getSingleResult();
            return Optional.ofNullable(docteur);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Docteur> findAvailableDocteurs(String specialite) {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT d FROM Docteur d WHERE d.specialite = :specialite " +
                    "AND d.idPersonne NOT IN (SELECT c.docteur.idPersonne FROM Consultation c WHERE c.statut = 'EN_COURS')";
            return em.createQuery(jpql, Docteur.class)
                    .setParameter("specialite", specialite)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
