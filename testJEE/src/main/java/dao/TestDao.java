package dao;

import java.sql.Date;
import java.time.LocalDate;

public class TestDao {

    public static void main(String[] args) {
        IDao d = new DaoImpl();

        // Add
        Student sAdd = new Student();
        sAdd.setFirstname("AAAA");
        sAdd.setLastname("BBB");
        sAdd.setDatebirth(Date.valueOf(LocalDate.of(2001, 1, 1)));
        // d.addStudent(sAdd);

        // List all
        // d.getAllStudent().forEach(st ->
        //     System.out.println(st.getId() + " | " + st.getFirstname() + " | " + st.getLastname() + " | " + st.getDatebirth())
        // );

        // Get by id
        // System.out.println(d.getStudentById(2));

        // Update
        Student sUpdate = new Student();
        sUpdate.setFirstname("eeee");
        sUpdate.setLastname("ffff");
        sUpdate.setDatebirth(Date.valueOf(LocalDate.of(2001, 1, 1)));
        // d.updateStudent(2, sUpdate);

        // Delete
        d.deleteStudent(2);
    }
}