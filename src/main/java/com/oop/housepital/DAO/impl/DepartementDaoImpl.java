package com.oop.housepital.DAO.impl;

import com.oop.housepital.DAO.IDepartementDao;
import com.oop.housepital.entities.Departement;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DepartementDaoImpl implements IDepartementDao {

    EntityManagerFactory emf;

    public DepartementDaoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }

    @Override
    public void save(Departement departement) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(departement);
            em.getTransaction().commit();
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            em.close();
        }
    }

    @Override
    public void update(Departement departement) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(departement);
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
            Departement departement = em.find(Departement.class, id);
            if (departement != null){
                em.remove(departement);
            }else{
                throw new Exception("departement id not found");
            }
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            em.close();
        }
    }
}
