package com.oop.housepital.entities;

import com.oop.housepital.entities.enume.Role;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Patient extends Personne {

    private Double poids;
    private Double taille;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Consultation> consultations = new HashSet<>();

    public Patient() {
        super();
    }

    public Patient(String nom, String prenom, String email, String motDePasse) {
        super(nom, prenom, email, motDePasse, Role.PATIENT);
    }

    // Getters and Setters
    public Double getPoids() {
        return poids;
    }

    public void setPoids(Double poids) {
        this.poids = poids;
    }

    public Double getTaille() {
        return taille;
    }

    public void setTaille(Double taille) {
        this.taille = taille;
    }

    public Set<Consultation> getConsultations() {
        return consultations;
    }

    public void setConsultations(Set<Consultation> consultations) {
        this.consultations = consultations;
    }

    // Helper methods for bidirectional relationship
    public void addConsultation(Consultation consultation) {
        consultations.add(consultation);
        consultation.setPatient(this);
    }

    public void removeConsultation(Consultation consultation) {
        consultations.remove(consultation);
        consultation.setPatient(null);
    }
}