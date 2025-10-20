package com.oop.housepital.repository;

import java.util.Optional;

import com.oop.housepital.entities.Personne;

public interface IAuthRepo {
    Optional<Personne> findByEmail(String email);
    Optional<Personne> findByEmailAndPassword(String email, String password);
}

