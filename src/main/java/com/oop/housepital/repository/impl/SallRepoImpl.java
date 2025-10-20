package com.oop.housepital.repository.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.oop.housepital.entities.Salle;
import com.oop.housepital.repository.ISallRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class SallRepoImpl implements ISallRepo {

    EntityManagerFactory emf;

    public SallRepoImpl(){
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }

    @Override
    public Optional<Salle> findById(int idSalle) {
        EntityManager em = emf.createEntityManager();
        try {
            Optional<Salle> salle = Optional.ofNullable(em.find(Salle.class, idSalle));
            if (salle.isPresent()){
                return salle;
            }else {
                throw new Exception("salle id not exist");
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Salle> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT s FROM Salle s", Salle.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Salle> findByDepartement(int idDepartement) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT s FROM Salle s WHERE s.departement.idDepartement = :idDepartement", Salle.class)
                    .setParameter("idDepartement", idDepartement)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Salle> findAvailableSalles(LocalDateTime creneaux) {
        try (EntityManager em = emf.createEntityManager()) {
            String jpql = "SELECT s FROM Salle s WHERE s.idSalle NOT IN " +
                    "(SELECT c.salle.idSalle FROM Consultation c WHERE c.date = :creneaux AND c.statut = 'EN_COURS')";
            return em.createQuery(jpql, Salle.class)
                    .setParameter("creneaux", creneaux)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Optional<Salle> findByNom(String nomSalle) {
        try (EntityManager em = emf.createEntityManager()) {
            Salle salle = em.createQuery("SELECT s FROM Salle s WHERE s.nomSalle = :nomSalle", Salle.class)
                    .setParameter("nomSalle", nomSalle)
                    .getSingleResult();
            return Optional.ofNullable(salle);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Salle> findByCapaciteMinimum(int capaciteMin) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT s FROM Salle s WHERE s.capacite >= :capaciteMin", Salle.class)
                    .setParameter("capaciteMin", capaciteMin)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Salle> findByCapaciteMaximum(int capaciteMax) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT s FROM Salle s WHERE s.capacite <= :capaciteMax", Salle.class)
                    .setParameter("capaciteMax", capaciteMax)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}

