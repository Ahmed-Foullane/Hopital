package com.oop.housepital.repository.impl;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ConsultationRepoImpl implements IConsultationRepo {

    EntityManagerFactory emf;

    public ConsultationRepoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }


    @Override
    public Optional<Consultation> findById(Long idConsultation) {
        EntityManager em = emf.createEntityManager();
        try {
            Optional<Consultation> consultation = Optional.ofNullable(em.find(Consultation.class, idConsultation));
            if (consultation.isPresent()){
                return consultation;
            }else {
                throw new Exception("consultation id not exist");
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Consultation> findAll() {
       EntityManager em = emf.createEntityManager();
       try {
           return em.createQuery("SELECT c from Consultation c", Consultation.class).getResultList();
       }catch (Exception e){
           throw new RuntimeException(e.getMessage());
       }
    }


    @Override
    public List<Consultation> findByPatient(Long idPatient) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("select c from Consultation c where c.patient.id = :idPatient", Consultation.class)
                    .setParameter("idPatient", idPatient).getResultList();
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            em.close();
        }
    }

    @Override
    public List<Consultation> findByDocteur(Long idDocteur) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("select c from Consultation c where c.idDocteur = :idDocteur", Consultation.class)
                    .setParameter("idDocteur", idDocteur).getResultList();
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            em.close();
        }
    }

    @Override
    public List<Consultation> findByDate(LocalDate date) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("select c from Consultation c where c.date = :date", Consultation.class)
                    .setParameter("date", date).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Consultation> findByStatut(ConsultationStatus statut) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("select c from Consultation c where c.statut = :statut", Consultation.class)
                    .setParameter("statut", statut).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public boolean updateStatut(Long idConsultation, String newStatut) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Consultation consultation = em.find(Consultation.class, idConsultation);
            if (consultation == null) {
                return false;
            }
            consultation.setStatut(ConsultationStatus.valueOf(newStatut));
            em.getTransaction().commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public List<Consultation> findUpcomingConsultations(Long idPatient) {
        try (EntityManager em = emf.createEntityManager()) {
            String query = "SELECT c FROM Consultation c " +
                    "WHERE c.patient.id = :idPatient " +
                    "AND c.date > CURRENT_TIMESTAMP " +
                    "ORDER BY c.date ASC";

            return em.createQuery(query, Consultation.class)
                    .setParameter("idPatient", idPatient)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

}
