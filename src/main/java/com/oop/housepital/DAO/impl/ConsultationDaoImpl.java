package com.oop.housepital.DAO.impl;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.DAO.IConsultationDao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ConsultationDaoImpl implements IConsultationDao {
    EntityManagerFactory emf;

    public ConsultationDaoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }
    @Override
    public void save(Consultation consultation) {
        EntityManager entityManager = emf.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(consultation);
            entityManager.getTransaction().commit();
        }catch (Exception e){
            entityManager.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            entityManager.close();
        }
    }

    @Override
    public void update(Consultation consultation) {
        EntityManager entityManager = emf.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.merge(consultation);
            entityManager.getTransaction().commit();
        }catch (Exception e){
            entityManager.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            entityManager.close();
        }
    }

    @Override
    public void remove(Long id) {
        EntityManager entityManager = emf.createEntityManager();
        try {
            Consultation consultation = entityManager.find(Consultation.class, id);
            if (consultation != null){
                entityManager.remove(consultation);
            }else {
                throw new Exception("consultation id not found");
            }
        }catch (Exception e){
            entityManager.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            entityManager.close();
        }
        // here we have
    }
}
