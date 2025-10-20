package com.oop.housepital.service.admin.manageDocteurs;

import java.util.List;
import java.util.Optional;

import com.oop.housepital.DAO.IDocteurDao;
import com.oop.housepital.DAO.impl.DocteurDaoImpl;
import com.oop.housepital.entities.Departement;
import com.oop.housepital.entities.Docteur;
import com.oop.housepital.repository.IDepartementRepo;
import com.oop.housepital.repository.IDocteurRepo;
import com.oop.housepital.repository.impl.DepartementRepoImpl;
import com.oop.housepital.repository.impl.DocteurRepoImpl;

public class ManageDocteursImpl implements IManageDocteursService {

    private final IDocteurRepo docteurRepo;
    private final IDocteurDao docteurDao;
    private final IDepartementRepo departementRepo;

    public ManageDocteursImpl() {
        this.docteurRepo = new DocteurRepoImpl();
        this.docteurDao = new DocteurDaoImpl();
        this.departementRepo = new DepartementRepoImpl();
    }

    public ManageDocteursImpl(IDocteurRepo docteurRepo, IDocteurDao docteurDao, IDepartementRepo departementRepo) {
        this.docteurRepo = docteurRepo;
        this.docteurDao = docteurDao;
        this.departementRepo = departementRepo;
    }

    @Override
    public List<Docteur> getAllDocteurs() {
        return docteurRepo.findAll();
    }

    @Override
    public Docteur createDocteur(Docteur docteur) {
        docteurDao.save(docteur);
        return docteur;
    }

    @Override
    public Docteur updateDocteur(Docteur docteur) {
        docteurDao.update(docteur);
        return docteur;
    }

    @Override
    public void deleteDocteur(Long id) {


        Optional<Docteur> docteurOpt = docteurRepo.findById(id);
        if (!docteurOpt.isPresent()) {
            throw new RuntimeException("there's no doctor with this id " + id);
        }
        Docteur docteur = docteurOpt.get();

        // check if doctor has consultations
        if (docteur.getConsultations() != null && !docteur.getConsultations().isEmpty()) {
            long consultationsActives = docteur.getConsultations().stream()
                    .filter(c -> c.getStatut() != null)
                    .filter(c -> c.getStatut().name().equals("RESERVEE") ||
                            c.getStatut().name().equals("VALIDEE"))
                    .count();
            if (consultationsActives > 0) {
                throw new IllegalStateException("you can't delete a doctor if he has consultation not done yet");
            }
        }
        docteurDao.remove(id);
    }

    @Override
    public List<Docteur> getDocteursByDepartement(Long idDepartement) {
        return docteurRepo.findByDepartement(idDepartement);
    }

    @Override
    public List<Docteur> getDocteursBySpecialite(String specialite) {
        return docteurRepo.findBySpecialite(specialite);
    }

    @Override
    public Docteur rattacherDocteurADepartement(Long idDocteur, Long idDepartement) {

        Optional<Docteur> docteurOpt = docteurRepo.findById(idDocteur);
        if (!docteurOpt.isPresent()) {
            throw new RuntimeException("there's not doctor with this id: " + idDocteur);
        }

        Optional<Departement> departementOpt = departementRepo.findById(idDepartement);
        if (!departementOpt.isPresent()) {
            throw new RuntimeException("there's not department with this id: " + idDepartement);
        }

        Docteur docteur = docteurOpt.get();
        Departement departement = departementOpt.get();

        docteur.setDepartement(departement);
        docteurDao.update(docteur);

        return docteur;
    }

    @Override
    public long countDocteurs() {
        return docteurRepo.findAll().size();
    }

    @Override
    public long countDocteursByDepartement(Long idDepartement) {
        return docteurRepo.findByDepartement(idDepartement).size();
    }
}
