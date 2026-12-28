
package dao;

import java.sql.Date;
import java.time.LocalDate;

public class TestDao {

    public static void main(String[] args) {

        DaoImpl d = new DaoImpl();

        // 1. ADD
        // d.addStudent(new Student("AAAA", "BBB",
        //         Date.valueOf(LocalDate.of(2001, 1, 1))));

        // 2. DISPLAY ALL
        // d.getAllStudent().forEach(System.out::println);

        // 3. SEARCH BY ID
        // System.out.println(d.getStudentById(2));

        // 4. UPDATE
        // d.updateStudent(2, new Student("EEEE", "FFFF",
        //         Date.valueOf(LocalDate.of(2001, 1, 1))));

        // 5. DELETE
        // d.deleteStudent(2);
    }
}
