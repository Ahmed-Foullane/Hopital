package com.oop.housepital.entities;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Departement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDepartement;

    @Column(nullable = false)
    private String nom;

    @OneToMany(mappedBy = "departement", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Docteur> docteurs = new HashSet<>();


    // Constructors
    public Departement() {}

    public Departement(String nom) {
        this.nom = nom;
    }

    public Long getIdDepartement() {
        return idDepartement;
    }

    public void setIdDepartement(Long idDepartement) {
        this.idDepartement = idDepartement;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Set<Docteur> getDocteurs() {
        return docteurs;
    }

    public void setDocteurs(Set<Docteur> docteurs) {
        this.docteurs = docteurs;
    }


}