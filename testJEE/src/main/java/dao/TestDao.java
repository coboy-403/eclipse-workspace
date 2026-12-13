package dao;

import java.sql.Date;
import java.time.LocalDate;

public class TestDao {

	public static void main(String[] args) {
		DaoImpl d= new DaoImpl();
		//d.addStudent(new Student("AAAA", "BBB", Date.valueOf(LocalDate.of(2001, 1, 1))));
	
	
//       d.getAllStudent().forEach(st -> {
//    	   System.out.println(st.toString());
//       });
       
     //  System.out.println(d.getStudentById(2));
		
		//d.updateStudent(2, new Student("eeee","ffff", Date.valueOf(LocalDate.of(2001, 1, 1))));
	d.deleteStudent(2);
	
	}

}