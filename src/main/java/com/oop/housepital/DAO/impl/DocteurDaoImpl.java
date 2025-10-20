package com.oop.housepital.DAO.impl;

import com.oop.housepital.DAO.IDocteurDao;
import com.oop.housepital.entities.Docteur;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DocteurDaoImpl implements IDocteurDao {

    private EntityManagerFactory emf;
    public DocteurDaoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }

    @Override
    public void save(Docteur docteur) {
        EntityManager entityManager = emf.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(docteur);
            entityManager.getTransaction().commit();
        }catch (Exception e){
            entityManager.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            entityManager.close();
        }

    }

    @Override
    public void update(Docteur docteur) {
        EntityManager entityManager = emf.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.merge(docteur);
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
        try{
            entityManager.getTransaction().begin();
            Docteur docteur = entityManager.find(Docteur.class, id);
            if (docteur != null){
                entityManager.remove(docteur);
            }else{
                throw new Exception("docteur id not found");
            }
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            entityManager.close();
        }
    }
}
