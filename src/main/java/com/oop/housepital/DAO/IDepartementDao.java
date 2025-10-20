package com.oop.housepital.DAO;

import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Departement;

public interface IDepartementDao {
    void save(Departement departement );
    void update(Departement departement);
    void remove(Long id);
}
