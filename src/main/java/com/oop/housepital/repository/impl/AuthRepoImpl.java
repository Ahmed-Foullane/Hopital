package com.oop.housepital.repository.impl;

import java.util.Optional;

import com.oop.housepital.entities.Personne;
import com.oop.housepital.repository.IAuthRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class AuthRepoImpl implements IAuthRepo {

    private EntityManagerFactory emf;

    public AuthRepoImpl() {
        this.emf = Persistence.createEntityManagerFactory("hopitalPU");
    }

    @Override
    public Optional<Personne> findByEmail(String email) {
        try (EntityManager em = emf.createEntityManager()) {
            Personne personne = em.createQuery(
                    "SELECT p FROM Personne p WHERE p.email = :email", Personne.class)
                    .setParameter("email", email)
                    .getSingleResult();
            return Optional.ofNullable(personne);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Personne> findByEmailAndPassword(String email, String password) {
        try (EntityManager em = emf.createEntityManager()) {
            Personne personne = em.createQuery(
                    "SELECT p FROM Personne p WHERE p.email = :email AND p.motDePasse = :password", Personne.class)
                    .setParameter("email", email)
                    .setParameter("password", password)
                    .getSingleResult();
            return Optional.ofNullable(personne);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}

