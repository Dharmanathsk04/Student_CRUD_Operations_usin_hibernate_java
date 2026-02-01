package hb_emp_mt;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertEmp {

    public static void main(String[] args) {

        System.out.println("=== Hibernate Employee Insert Application ===");

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Employee e1 = new Employee("Rajesh", "HR", 77000);
        Employee e2 = new Employee("Priya", "IT", 85000);
        Employee e3 = new Employee("Amit", "Finance", 92000);

        session.save(e1);
        session.save(e2);
        session.save(e3);

        tx.commit();

        System.out.println("✅ Inserted Successfully");
        System.out.println(e1.getId() + " " + e1.getName());
        System.out.println(e2.getId() + " " + e2.getName());
        System.out.println(e3.getId() + " " + e3.getName());

        session.close();
        sf.close();
    }
}
