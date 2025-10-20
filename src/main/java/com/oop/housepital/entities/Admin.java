package com.oop.housepital.entities;

import com.oop.housepital.entities.enume.Role;

import jakarta.persistence.Entity;

@Entity
public class Admin extends Personne {

    public Admin() {
        super();
    }

    public Admin(String nom, String prenom, String email, String motDePasse) {
        super(nom, prenom, email, motDePasse, Role.ADMIN);
    }
}