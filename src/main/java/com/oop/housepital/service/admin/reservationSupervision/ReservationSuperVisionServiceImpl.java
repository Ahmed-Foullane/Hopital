package com.oop.housepital.service.admin.reservationSupervision;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;

public class ReservationSuperVisionServiceImpl implements IReservationSuperVisionService {

    private final IConsultationRepo consultationRepo;

    public ReservationSuperVisionServiceImpl() {
        this.consultationRepo = new ConsultationRepoImpl();
    }

    public ReservationSuperVisionServiceImpl(IConsultationRepo consultationRepo) {
        this.consultationRepo = consultationRepo;
    }

    @Override
    public List<Consultation> getAllReservations() {
        return consultationRepo.findAll();
    }

    @Override
    public List<Consultation> getReservationsByStatut(ConsultationStatus statut) {

        return consultationRepo.findAll().stream()
                .filter(c -> c.getStatut() == statut)
                .collect(Collectors.toList());
    }

    @Override
    public List<Consultation> getReservationsByDate(LocalDate date) {
        return consultationRepo.findAll().stream()
                .filter(c -> c.getDate().toLocalDate().equals(date))
                .collect(Collectors.toList());
    }

    @Override
    public List<Consultation> getReservationsByPeriode(LocalDate debut, LocalDate fin) {

        return consultationRepo.findAll().stream()
                .filter(c -> {
                    LocalDate consultationDate = c.getDate().toLocalDate();
                    return !consultationDate.isBefore(debut) && !consultationDate.isAfter(fin);
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<Consultation> getReservationsEnAttente() {
        return consultationRepo.findAll().stream()
                .filter(c -> c.getStatut() == ConsultationStatus.RESERVEE)
                .collect(Collectors.toList());
    }

    @Override
    public List<Consultation> getReservationsByDocteur(Long idDocteur) {
        return consultationRepo.findByDocteur(idDocteur);
    }

    @Override
    public List<Consultation> getReservationsByPatient(Long idPatient) {
        return consultationRepo.findByPatient(idPatient);
    }

    @Override
    public long countReservationsEnAttente() {
        return consultationRepo.findAll().stream()
                .filter(c -> c.getStatut() == ConsultationStatus.RESERVEE)
                .count();
    }
}
