package service;

import java.util.List;

import dao.StudentMatiereDao;
import model.StudentMatiere;

public class StudentMatiereService {

    private StudentMatiereDao dao = new StudentMatiereDao();

    public List<StudentMatiere> getMatieresByStudent(int studentId) {
        return dao.findByStudent(studentId);
    }

    public boolean addMatiere(int studentId, int matiereId, double coefficient) {
        return dao.add(studentId, matiereId, coefficient);
    }

    public boolean updateNoteAndCoeff(int studentId, int matiereId, Double note, double coefficient) {
        return dao.update(studentId, matiereId, note, coefficient);
    }

    public boolean deleteMatiere(int studentId, int matiereId) {
        return dao.delete(studentId, matiereId);
    }

    public double calculerMoyenne(List<StudentMatiere> liste) {
        if (liste == null || liste.isEmpty()) {
            return 0.0;
        }

        double sommeNotes = 0.0;
        double sommeCoeffs = 0.0;

        for (StudentMatiere sm : liste) {
            if (sm.getNote() != null) {
                double coeff = sm.getCoefficient() > 0 ? sm.getCoefficient() : 1.0;
                sommeNotes += sm.getNote() * coeff;
                sommeCoeffs += coeff;
            }
        }

        if (sommeCoeffs == 0.0) {
            return 0.0;
        }

        return sommeNotes / sommeCoeffs;
    }
}