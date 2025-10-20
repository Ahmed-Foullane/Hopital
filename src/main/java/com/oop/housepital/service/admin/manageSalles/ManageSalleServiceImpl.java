package com.oop.housepital.service.admin.manageSalles;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import com.oop.housepital.DAO.ISallDao;
import com.oop.housepital.DAO.impl.SalleDaoImpl;
import com.oop.housepital.entities.Consultation;
import com.oop.housepital.entities.Salle;
import com.oop.housepital.entities.enume.ConsultationStatus;
import com.oop.housepital.repository.IConsultationRepo;
import com.oop.housepital.repository.ISallRepo;
import com.oop.housepital.repository.impl.ConsultationRepoImpl;
import com.oop.housepital.repository.impl.SallRepoImpl;

public class ManageSalleServiceImpl implements IManageSalleService{

    private final ISallRepo sallRepo;
    private final ISallDao sallDao;
    private final IConsultationRepo consultationRepo;

    public ManageSalleServiceImpl() {
        this.sallRepo = new SallRepoImpl();
        this.sallDao = new SalleDaoImpl();
        this.consultationRepo = new ConsultationRepoImpl();
    }

    public ManageSalleServiceImpl(ISallRepo sallRepo, ISallDao sallDao, IConsultationRepo consultationRepo) {
        this.sallDao = sallDao;
        this.sallRepo = sallRepo;
        this.consultationRepo = consultationRepo;
    }


    @Override
    public List<Salle> getAllSalles() {
        return sallRepo.findAll();
    }

    @Override
    public void createSalle(Salle salle) {
        if (salle == null) {
            throw new IllegalArgumentException("salle must not be null");
        }
        Optional<Salle> existing = sallRepo.findByNom(salle.getNomSalle());
        if (existing.isPresent()) {
            throw new IllegalStateException("there's a salle with this name");
        }
        sallDao.save(salle);
    }

    @Override
    public void updateSalle(Salle salle) {
        Optional<Salle> duplicatedSalle = sallRepo.findByNom(salle.getNomSalle());
        if (duplicatedSalle.isPresent()){
            if (!Objects.equals(duplicatedSalle.get().getIdSalle(), salle.getIdSalle())){
                throw new IllegalStateException("there's already salle with this name");
            }
        }
        sallDao.update(salle);
    }

    @Override
    public void deleteSalle(Long id) {
        sallDao.remove(id);
    }


    @Override
    public Optional<Salle> getSalleByNom(String nomSalle) {
        return sallRepo.findByNom(nomSalle);
    }

    @Override
    public long countSalles() {
        return 0;
    }
}
