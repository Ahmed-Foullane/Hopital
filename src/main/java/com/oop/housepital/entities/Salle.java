package com.oop.housepital.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSalle;

    @Column(nullable = false)
    private Long capacite;

    private LocalDateTime creneaux;

    @Column(nullable = false)
    private String nomSalle;

    public Salle() {}

    public Salle(String nomSalle, Long capacite) {
        this.nomSalle = nomSalle;
        this.capacite = capacite;
    }

    public Long getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(Long idSalle) {
        this.idSalle = idSalle;
    }

    public Long getCapacite() {
        return capacite;
    }

    public void setCapacite(Long capacite) {
        this.capacite = capacite;
    }

    public LocalDateTime getCreneaux() {
        return creneaux;
    }

    public void setCreneaux(LocalDateTime creneaux) {
        this.creneaux = creneaux;
    }

    public String getNomSalle() {
        return nomSalle;
    }

    public void setNomSalle(String nomSalle) {
        this.nomSalle = nomSalle;
    }

//    public Departement getDepartement() {
//        return departement;
//    }
//
//    public void setDepartement(Departement departement) {
//        this.departement = departement;
//    }
//
//    public Set<Consultation> getConsultations() {
//        return consultations;
//    }
//
//    public void setConsultations(Set<Consultation> consultations) {
//        this.consultations = consultations;
//    }
}