package service;

import dao.MatiereDao;
import model.Matiere;
import java.util.List;

public class MatiereService {

    private MatiereDao dao = new MatiereDao();

    public List<Matiere> getAllMatieres() {
        return dao.findAll();
    }

    public boolean addMatiere(Matiere matiere) {
        if (matiere == null || matiere.getNom() == null ||
            matiere.getNom().trim().isEmpty()) {
            return false;
        }

        return dao.add(matiere);
    }

    public boolean updateMatiere(Matiere matiere) {
        if (matiere == null || matiere.getId() <= 0 ||
            matiere.getNom() == null || matiere.getNom().trim().isEmpty()) {
            return false;
        }

        return dao.update(matiere);
    }

    public boolean deleteMatiere(int id) {
        if (id <= 0) return false;
        return dao.delete(id);
    }
}