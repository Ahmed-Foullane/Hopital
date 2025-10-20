package com.oop.housepital.entities;

import com.oop.housepital.entities.enume.Role;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Docteur extends Personne {

    private String specialite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departement_id")
    private Departement departement;

    @OneToMany(mappedBy = "docteur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Consultation> consultations = new HashSet<>();

    @OneToOne
    @JoinColumn(name = "salle_id")
    private Salle salle;

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public Docteur() {
        super();
    }

    public Docteur(String nom, String prenom, String email, String motDePasse, String specialite) {
        super(nom, prenom, email, motDePasse, Role.DOCTEUR);
        this.specialite = specialite;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    public Set<Consultation> getConsultations() {
        return consultations;
    }

    public void setConsultations(Set<Consultation> consultations) {
        this.consultations = consultations;
    }

}