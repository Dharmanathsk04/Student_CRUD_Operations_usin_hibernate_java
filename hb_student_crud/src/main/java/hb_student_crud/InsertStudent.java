package hb_student_crud;

import org.hibernate.Transaction;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class InsertStudent {

	
	public static void main(String[] args) {
		
		
		SessionFactory factory = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Student.class)
				.buildSessionFactory();
				
				
				
				Session session = factory.openSession();
		Transaction  tx = null;
		
		
		try {
			
			 tx = session.beginTransaction();
			
			
			Student s1 = new Student("Rahul Sharma ","rahul@example.com","java",95.5);
			Student s2 = new Student("Priya patel","priya@example.com","c++",78.8);
			Student s3 = new Student("Amit Kumar","amit@example.com","python",88.9);
			Student s4 = new Student("Sneha singh ","sneha@example.com","web",89.5);
			
			
			session.save(s1);
			session.save(s2);
			session.save(s3);
			session.save(s4);
			
			
			tx.commit();
			
			System.out.println("4 students inserted successfulyy!!!!!!!!!!!!!");
			
			
		}  catch(Exception e) {
			
			if(tx != null)  tx.rollback();
			e.printStackTrace();
			
		} finally {
			
			session.close();
			factory.close();
		}
	   
	}
}
