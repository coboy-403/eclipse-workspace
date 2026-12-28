
package model;

public class StudentMatiere {

    private int id;
    private int studentId;
    private int matiereId;
    private double coefficient;
    private Double note;
    private String matiereNom;

    public StudentMatiere() {
    }

    public StudentMatiere(int id, int studentId, int matiereId,
                          double coefficient, Double note, String matiereNom) {
        this.id = id;
        this.studentId = studentId;
        this.matiereId = matiereId;
        this.coefficient = coefficient;
        this.note = note;
        this.matiereNom = matiereNom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getMatiereId() {
        return matiereId;
    }

    public void setMatiereId(int matiereId) {
        this.matiereId = matiereId;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(double coefficient) {
        this.coefficient = coefficient;
    }

    public Double getNote() {
        return note;
    }

    public void setNote(Double note) {
        this.note = note;
    }

    public String getMatiereNom() {
        return matiereNom;
    }

    public void setMatiereNom(String matiereNom) {
        this.matiereNom = matiereNom;
    }
}
