package com.oop.housepital.service.docteur.reservationManagement;

import java.util.List;

import com.oop.housepital.entities.Consultation;

public interface IReservationManagementService {
    List<Consultation> viewReservations(Long docteurId);
    Consultation validateReservation(Long consultationId);
    Consultation refuseReservation(Long consultationId);
}

