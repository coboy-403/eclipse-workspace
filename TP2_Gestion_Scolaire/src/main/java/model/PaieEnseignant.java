package model;

import java.io.Serializable;

public class PaieEnseignant implements Serializable {

    private static final long serialVersionUID = 1L;

    private int enseignantId;
    private String profNom;
    private int matiereId;
    private String matiereNom;
    private double heuresEffectuees;
    private double tarifHeure;
    private double montantMatiere;

    public PaieEnseignant() {
    }

    public PaieEnseignant(int enseignantId, String profNom, int matiereId, String matiereNom,
                          double heuresEffectuees, double tarifHeure, double montantMatiere) {
        this.enseignantId = enseignantId;
        this.profNom = profNom;
        this.matiereId = matiereId;
        this.matiereNom = matiereNom;
        this.heuresEffectuees = heuresEffectuees;
        this.tarifHeure = tarifHeure;
        this.montantMatiere = montantMatiere;
    }

    public int getEnseignantId() {
        return enseignantId;
    }

    public void setEnseignantId(int enseignantId) {
        this.enseignantId = enseignantId;
    }

    public String getProfNom() {
        return profNom;
    }

    public void setProfNom(String profNom) {
        this.profNom = profNom;
    }

    public int getMatiereId() {
        return matiereId;
    }

    public void setMatiereId(int matiereId) {
        this.matiereId = matiereId;
    }

    public String getMatiereNom() {
        return matiereNom;
    }

    public void setMatiereNom(String matiereNom) {
        this.matiereNom = matiereNom;
    }

    public double getHeuresEffectuees() {
        return heuresEffectuees;
    }

    public void setHeuresEffectuees(double heuresEffectuees) {
        this.heuresEffectuees = heuresEffectuees;
    }

    public double getTarifHeure() {
        return tarifHeure;
    }

    public void setTarifHeure(double tarifHeure) {
        this.tarifHeure = tarifHeure;
    }

    public double getMontantMatiere() {
        return montantMatiere;
    }

    public void setMontantMatiere(double montantMatiere) {
        this.montantMatiere = montantMatiere;
    }
}