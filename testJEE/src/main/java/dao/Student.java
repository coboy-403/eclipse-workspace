package dao;

import java.sql.Date;

public class Student {
    private int id;
    private String firstname;
    private String lastname;
    private Date datebirth;

    public Student() {
    }

    public Student(String firstname, String lastname, Date datebirth) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.datebirth = datebirth;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public Date getDatebirth() { return datebirth; }
    public void setDatebirth(Date datebirth) { this.datebirth = datebirth; }
}