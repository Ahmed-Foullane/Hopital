package com.oop.housepital.DAO;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Salle;

public interface ISallDao {
    void save(Salle salle );
    void update(Salle salle);
    void remove(Long id);
}
