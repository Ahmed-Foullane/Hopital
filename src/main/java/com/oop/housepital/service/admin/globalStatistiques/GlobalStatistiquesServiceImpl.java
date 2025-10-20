package com.oop.housepital.service.admin.globalStatistiques;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.IPatientRepo;
import com.oop.housepital.repository.ISallRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;
import com.oop.housepital.repository.impl.PatientRepoImpl;
import com.oop.housepital.repository.impl.SallRepoImpl;

public class GlobalStatistiquesServiceImpl implements IGlobalStatistiquesService{
    private final IConsultationRepo consultationRepo;
    private final IPatientRepo patientRepo;
    private final ISallRepo salleRepo;

    public GlobalStatistiquesServiceImpl() {
        this.consultationRepo = new ConsultationRepoImpl();
        this.patientRepo = new PatientRepoImpl();
        this.salleRepo = new SallRepoImpl();
    }

    @Override
    public List<Consultation> rechercherConsultations(String keyword) {

        List<Consultation> allConsultations = consultationRepo.findAll();
        String lowerKeyword = keyword.toLowerCase().trim();
        return allConsultations.stream()
                .filter(c -> {
                    boolean matchPatient = c.getPatient() != null &&
                            (c.getPatient().getNom().toLowerCase().contains(lowerKeyword) ||
                                    c.getPatient().getPrenom().toLowerCase().contains(lowerKeyword));

                    boolean matchDocteur = c.getDocteur() != null &&
                            (c.getDocteur().getNom().toLowerCase().contains(lowerKeyword) ||
                                    c.getDocteur().getPrenom().toLowerCase().contains(lowerKeyword));

                    boolean matchStatut = c.getStatut() != null &&
                            c.getStatut().name().toLowerCase().contains(lowerKeyword);

                    boolean matchCompteRendu = c.getCompteRendu() != null &&
                            c.getCompteRendu().toLowerCase().contains(lowerKeyword);

                    return matchPatient || matchDocteur || matchStatut || matchCompteRendu;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<Consultation> filtrerConsultations(ConsultationStatus statut, LocalDate dateDebut, LocalDate dateFin, Long idDepartement, Long idDocteur) {
        List<Consultation> consultations = consultationRepo.findAll();
        return consultations.stream()
                .filter(c -> statut == null || c.getStatut() == statut)
                .filter(c -> dateDebut == null || c.getDate().toLocalDate().isAfter(dateDebut.minusDays(1)))
                .filter(c -> dateFin == null || c.getDate().toLocalDate().isBefore(dateFin.plusDays(1)))
                .filter(c -> idDepartement == null || (c.getDocteur() != null &&
                        c.getDocteur().getDepartement() != null &&
                        c.getDocteur().getDepartement().getIdDepartement() == idDepartement))
                .filter(c -> idDocteur == null || (c.getDocteur() != null &&
                        c.getDocteur().getIdPersonne().equals(idDocteur)))
                .collect(Collectors.toList());
    }
    @Override
    public long countTotalPatients() {
        return  patientRepo.findAll().size();
    }

    @Override
    public long countTotalConsultations() {
        return consultationRepo.findAll().size();
    }

    @Override
    public long countConsultationsByStatut(ConsultationStatus statut) {
        return consultationRepo.findAll().stream()
                .filter(c -> c.getStatut() == statut)
                .count();
    }
}
