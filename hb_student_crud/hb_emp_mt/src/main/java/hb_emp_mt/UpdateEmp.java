package hb_emp_mt;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEmp {

    public static void main(String[] args) {

        System.out.println("=== Simple Employee Update Application ===");

        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;

        try {
            // Step 1: Setup Hibernate
            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            sessionFactory = cfg.buildSessionFactory();
            session = sessionFactory.openSession();
            
            System.out.println("Hibernate session opened successfully!");
            
            // Step 2: Begin transaction
            transaction = session.beginTransaction();
            
            // Step 3: UPDATE - Get employee by ID and modify
            System.out.println("\n1. Updating employee with ID 1...");
            Employee emp1 = session.get(Employee.class, 1);
            
            if (emp1 != null) {
                System.out.println("Found employee: " + emp1.getName());
                System.out.println("Old salary: " + emp1.getSalary());
                
                // Update employee details
                emp1.setName("Rajesh Updated");
                emp1.setSalary(90000.00);
                emp1.setDept("Senior HR");
                
                // No need to call update() explicitly when using get()
                // Hibernate automatically tracks changes
                System.out.println("Updated to: " + emp1.getName() + ", Salary: " + emp1.getSalary());
            } else {
                System.out.println("Employee with ID 1 not found. Please insert data first!");
            }
            
            // Step 4: UPDATE another employee
            System.out.println("\n2. Updating employee with ID 2...");
            Employee emp2 = session.get(Employee.class, 2);
            
            if (emp2 != null) {
                System.out.println("Found employee: " + emp2.getName());
                emp2.setSalary(emp2.getSalary() * 1.10); // 10% raise
                System.out.println("Gave 10% raise. New salary: " + emp2.getSalary());
            }
            
            // Step 5: Commit transaction (saves all changes)
            transaction.commit();
            System.out.println("\n✓ All updates saved to database!");
            
            // Step 6: Verify updates
            System.out.println("\n3. Verifying updates...");
            transaction = session.beginTransaction();
            
            System.out.println("\nFinal Employee List:");
            System.out.println("====================");
            
            for (int i = 1; i <= 3; i++) {
                Employee emp = session.get(Employee.class, i);
                if (emp != null) {
                    System.out.printf("ID: %d | Name: %-15s | Dept: %-10s | Salary: %.2f%n",
                        emp.getId(), emp.getName(), emp.getDept(), emp.getSalary());
                }
            }
            
            transaction.commit();
            
            System.out.println("\n✅ UPDATE OPERATION COMPLETED!");
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
            if (sessionFactory != null) sessionFactory.close();
        }
    }
}