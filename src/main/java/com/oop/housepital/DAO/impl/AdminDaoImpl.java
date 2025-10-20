package com.oop.housepital.DAO.impl;

import com.oop.housepital.DAO.IAdminDao;
import com.oop.housepital.entities.Admin;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class AdminDaoImpl implements IAdminDao {
    private EntityManagerFactory emf;

    public AdminDaoImpl(){

        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }

    @Override
    public void save(Admin admin) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(admin);
            em.getTransaction().commit();
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            em.close();
        }
    }

    @Override
    public void update(Admin admin) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(admin);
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
            em.getTransaction().begin();
            Admin admin = em.find(Admin.class, id);
            if (admin != null){
                em.remove(admin);
            }else{
                throw new Exception("admin id not found");
            }
            em.getTransaction().commit();
        }catch (Exception e){
            em.getTransaction().rollback();
            throw new RuntimeException(e.getMessage());
        }finally {
            em.close();
        }
    }
}

