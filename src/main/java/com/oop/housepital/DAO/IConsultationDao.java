package com.oop.housepital.DAO;

import com.oop.housepital.entities.Consultation;

public interface IConsultationDao {
    void save(Consultation consultation );
    void update(Consultation consultation);
    void remove(Long id);
}
