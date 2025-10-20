package com.oop.housepital.service.patient.manageAccount;

import com.oop.housepital.entities.Patient;

public interface ImanageAccountService {
    Patient createAccount(Patient patient);
    Patient updateAccount(Patient patient);
    Patient displayAccount(Long patientId);
}
