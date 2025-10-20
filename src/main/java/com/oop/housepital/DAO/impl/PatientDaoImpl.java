package com.oop.housepital.DAO.impl;

import com.oop.housepital.DAO.IPatientDao;
import com.oop.housepital.entities.Patient;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PatientDaoImpl implements IPatientDao {
    private EntityManagerFactory emf;

    public PatientDaoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }
    @Override
    public void save(Patient patient) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(patient);
            em.getTransaction().commit();
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            em.close();
        }
    }

    @Override
    public void update(Patient patient) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(patient);
            em.getTransaction().commit();
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            em.close();
        }
    }

    @Override
    public void remove(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            Patient patient = em.find(Patient.class, id);
            if (patient != null){
                em.remove(patient);
            }else{
                throw new Exception("patient id not found");
            }
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }
    }
}
