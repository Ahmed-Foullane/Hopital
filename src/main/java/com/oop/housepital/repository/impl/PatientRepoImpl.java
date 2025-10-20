package com.oop.housepital.repository.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Patient;
import com.oop.housepital.repository.IPatientRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PatientRepoImpl implements IPatientRepo {

    EntityManagerFactory emf;

    public PatientRepoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }

    @Override
    public Optional<Patient> findById(Long idPatient) {
        EntityManager em = emf.createEntityManager();
        try {
            Optional<Patient> patient = Optional.ofNullable(em.find(Patient.class, idPatient));
            if (patient.isPresent()){
                return patient;
            }else {

                throw new Exception("patient id not exist");
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Patient> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT p from Patient p", Patient.class).getResultList();
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }


    @Override
    public List<Patient> findPatientsByConsultationDate(LocalDate date) {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT DISTINCT p FROM Patient p " +
                    "JOIN p.consultations c " +
                    "WHERE DATE(c.date) = :date";
            return em.createQuery(jpql, Patient.class)
                    .setParameter("date", date)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Optional<Patient> findPatientWithConsultations(int idPatient) {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT p FROM Patient p LEFT JOIN FETCH p.consultations WHERE p.idPersonne = :idPatient";
            Patient patient = em.createQuery(jpql, Patient.class)
                    .setParameter("idPatient", idPatient)
                    .getSingleResult();
            return Optional.ofNullable(patient);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Patient> searchByNom(String nom) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT p FROM Patient p WHERE p.nom LIKE :nom", Patient.class)
                    .setParameter("nom", "%" + nom + "%")
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


}

