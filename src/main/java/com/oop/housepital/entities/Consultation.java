package com.oop.housepital.entities;

import com.oop.housepital.entities.enume.ConsultationStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultation")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idConsultation;

    @Column(nullable = false)
    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ConsultationStatus statut;

    @Column(columnDefinition = "TEXT")
    private String compteRendu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPatient", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDocteur", nullable = false)
    private Docteur docteur;

    // Constructors
    public Consultation() {}

    public Consultation(LocalDateTime date, ConsultationStatus statut, Patient patient, Docteur docteur) {
        this.date = date;
        this.statut = statut;
        this.patient = patient;
        this.docteur = docteur;
    }

    // Validation
    @PrePersist
    @PreUpdate
    private void validateConsultation() {
        if (docteur != null && patient != null &&
                docteur.getIdPersonne().equals(patient.getIdPersonne())) {
            throw new IllegalStateException("Un docteur ne peut pas se consulter lui-même");
        }
    }

    // Getters and Setters
    public Long getIdConsultation() {
        return idConsultation;
    }

    public void setIdConsultation(Long idConsultation) {
        this.idConsultation = idConsultation;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public ConsultationStatus getStatut() {
        return statut;
    }

    public void setStatut(ConsultationStatus statut) {
        this.statut = statut;
    }

    public String getCompteRendu() {
        return compteRendu;
    }

    public void setCompteRendu(String compteRendu) {
        this.compteRendu = compteRendu;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Docteur getDocteur() {
        return docteur;
    }

    public void setDocteur(Docteur docteur) {
        this.docteur = docteur;
    }
}