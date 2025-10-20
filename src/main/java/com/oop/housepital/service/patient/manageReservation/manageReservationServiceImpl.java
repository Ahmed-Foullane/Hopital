package com.oop.housepital.service.patient.manageReservation;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.oop.housepital.DAO.IConsultationDao;
import com.oop.housepital.DAO.impl.ConsultationDaoImpl;
import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Docteur;
import com.oop.housepital.entities.Patient;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.IDepartementRepo;
import com.oop.housepital.repository.IDocteurRepo;
import com.oop.housepital.repository.IPatientRepo;
import com.oop.housepital.repository.ISallRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;
import com.oop.housepital.repository.impl.DepartementRepoImpl;
import com.oop.housepital.repository.impl.DocteurRepoImpl;
import com.oop.housepital.repository.impl.PatientRepoImpl;
import com.oop.housepital.repository.impl.SallRepoImpl;

public class manageReservationServiceImpl implements ImanageReservationService{

    private final IConsultationDao consultationDao;
    private final IConsultationRepo consultationRepo;
    private final ISallRepo sallRepo;
    private final IDocteurRepo docteurRepo;
    private final IPatientRepo patientRepo;
    private final IDepartementRepo departementRepo;

    public manageReservationServiceImpl() {
        this.consultationDao = new ConsultationDaoImpl();
        this.consultationRepo = new ConsultationRepoImpl();
        this.sallRepo = new SallRepoImpl();
        this.docteurRepo = new DocteurRepoImpl();
        this.patientRepo = new PatientRepoImpl();
        this.departementRepo = new DepartementRepoImpl();
    }

    public manageReservationServiceImpl(IConsultationDao consultationDao, IConsultationRepo consultationRepo,
                                       ISallRepo sallRepo, IDocteurRepo docteurRepo,
                                       IPatientRepo patientRepo, IDepartementRepo departementRepo) {
        this.consultationDao = consultationDao;
        this.consultationRepo = consultationRepo;
        this.sallRepo = sallRepo;
        this.docteurRepo = docteurRepo;
        this.patientRepo = patientRepo;
        this.departementRepo = departementRepo;
    }


    private boolean isWithinBusinessHours(LocalDateTime date) {
        LocalTime time = date.toLocalTime();
        LocalTime startWork = LocalTime.of(8, 0);
        LocalTime endWork = LocalTime.of(18, 0);
        LocalTime lunchStart = LocalTime.of(12, 0);
        LocalTime lunchEnd = LocalTime.of(14, 0);

        // Check if before 8 AM or after 6 PM
        if (time.isBefore(startWork) || time.isAfter(endWork)) {
            return false;
        }

        // Check if during lunch break (12 PM - 2 PM)
        return time.isBefore(lunchStart) || !time.isBefore(lunchEnd);
    }

    @Override
    public List<Consultation> createReservation(Long patientId, LocalDateTime date, Long departementId) {

        // Business logic: Check if the time is within working hours
        if (!isWithinBusinessHours(date)) {
            return Collections.emptyList();
        }

        // Define the 30-minute range before and after the desired time
        LocalDateTime rangeStart = date.minusMinutes(30).truncatedTo(ChronoUnit.MINUTES);
        LocalDateTime rangeEnd = date.plusMinutes(30).truncatedTo(ChronoUnit.MINUTES);

        // Get all doctors in the department and sort them by number of consultations (least busy first)
        List<Docteur> docteurs = docteurRepo.findByDepartement(departementId)
                .stream()
                .sorted(Comparator.comparingInt(d -> d.getConsultations().size()))
                .collect(Collectors.toList());

        // Find the first doctor with no consultation in the target range
        Optional<Docteur> availableDoctor = docteurs.stream()
                .filter(d -> d.getConsultations().stream()
                        .filter(c -> c.getStatut() != ConsultationStatus.ANNULEE &&
                                c.getStatut() != ConsultationStatus.TERMINEE)
                        .noneMatch(c -> {
                            LocalDateTime consultationTime = c.getDate().truncatedTo(ChronoUnit.MINUTES);
                            // Check if consultation is within ±30 min range
                            return !consultationTime.isBefore(rangeStart) && !consultationTime.isAfter(rangeEnd);
                        })
                )
                .findFirst();

        if (availableDoctor.isPresent()) {
            Docteur selected = availableDoctor.get();
            Patient patient = patientRepo.findById(patientId).orElse(null);

            Consultation newConsultation = new Consultation();
            newConsultation.setDate(date.truncatedTo(ChronoUnit.MINUTES));
            newConsultation.setStatut(ConsultationStatus.RESERVEE);
            newConsultation.setDocteur(selected);
            newConsultation.setPatient(patient);

            consultationDao.save(newConsultation);

            return List.of(newConsultation);
        }

        return Collections.emptyList();
    }

}