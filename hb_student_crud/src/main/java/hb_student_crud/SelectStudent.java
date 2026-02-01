package hb_student_crud;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;  // LINE 5: Added missing import

public class SelectStudent {

    public static void main(String[] args) {
        
        // LINE 13-16: Fixed
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();  // LINE 16: Added semicolon
        
        Session session = factory.openSession();
        
        try {
            // LINE 24-26: Fixed
            System.out.println("======== All Students =========");
            List<Student> students = session.createQuery("from Student", Student.class).getResultList();
            
            // LINE 29-31: Fixed loop
            for(Student s : students) {
                System.out.println(s);
            }
            
            // LINE 34-39: Fixed
            System.out.println("\n=== STUDENT BY ID (1) ===");
            Student student = session.get(Student.class, 1);  // LINE 36: Added = sign
            
            if(student != null) {
                System.out.println(student);
            } else {
                System.out.println("Student not found");
            }
            
            // LINE 45-48: Fixed
            System.out.println("\n========= Students with marks > 80 =============");
            List<Student> topStudents = session.createQuery(
                "from Student s where s.marks > 80", Student.class)  // Fixed HQL
                .getResultList();
            
            // LINE 51-54: Fixed (different variable name)
            for(Student st : topStudents) {
                System.out.println(st);
            }
            
        } catch(Exception e) {  // LINE 57: Correct position
            e.printStackTrace();
        } finally {  // LINE 61
            session.close();
            factory.close();  // LINE 64
        }
    }
}