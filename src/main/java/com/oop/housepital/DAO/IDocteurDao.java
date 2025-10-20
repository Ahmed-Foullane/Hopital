package com.oop.housepital.DAO;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Docteur;

public interface IDocteurDao {
    void save(Docteur docteur );
    void update(Docteur docteur);
    void remove(Long id);
}
