package com.oop.housepital.DAO.impl;

import com.oop.housepital.DAO.ISallDao;
import com.oop.housepital.entities.Salle;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class SalleDaoImpl implements ISallDao {

    EntityManagerFactory emf;

    public SalleDaoImpl(){
        this.emf = Persistence.createEntityManagerFactory("Hopital");
    }

    @Override
    public void save(Salle salle) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(salle);
            em.getTransaction().commit();
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            em.close();
        }
    }

    @Override
    public void update(Salle salle) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(salle);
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
            Salle salle = em.find(Salle.class, id);
            if (salle != null){
                em.remove(salle);
            }else {
                throw new Exception("sall id not found");
            }
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            em.close();
        }

    }
}
