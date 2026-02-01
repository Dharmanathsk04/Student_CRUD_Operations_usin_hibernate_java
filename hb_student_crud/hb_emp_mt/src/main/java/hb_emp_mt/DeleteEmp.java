package hb_emp_mt;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteEmp {

    public static void main(String[] args) {

        System.out.println("=== Hibernate Employee Delete Application ===");

        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;

        try {
            // Setup
            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            sessionFactory = cfg.buildSessionFactory();
            session = sessionFactory.openSession();
            
            System.out.println("Session opened successfully");
            
            // Begin transaction
            transaction = session.beginTransaction();
            
            System.out.println("\n=== Deleting Employee Records ===");
            
            // METHOD 1: Delete by loading object first
            System.out.println("\n1. Deleting employee with ID 3...");
            Employee empToDelete = session.get(Employee.class, 3);
            
            if (empToDelete != null) {
                System.out.println("Found: " + empToDelete.getName() + " from " + empToDelete.getDept());
                session.delete(empToDelete);
                System.out.println("✅ Employee deleted successfully!");
            } else {
                System.out.println("❌ Employee with ID 3 not found!");
            }
            
            // METHOD 2: Delete using HQL (without loading object first)
            System.out.println("\n2. Deleting employee with ID 2 using HQL...");
            String hqlDelete = "DELETE FROM Employee WHERE id = :empId";
            int deletedCount = session.createQuery(hqlDelete)
                .setParameter("empId", 2)
                .executeUpdate();
            
            if (deletedCount > 0) {
                System.out.println("✅ HQL Delete successful! Deleted " + deletedCount + " record(s)");
            } else {
                System.out.println("⚠️ No employee found with ID 2");
            }
            
            // Commit transaction
            transaction.commit();
            System.out.println("\n✓ Transaction committed");
            
            // Verification
            System.out.println("\n=== Verification ===");
            transaction = session.beginTransaction();
            
            System.out.println("\nRemaining Employees:");
            System.out.println("====================");
            
            String hql = "FROM Employee";
            java.util.List<Employee> employees = session.createQuery(hql, Employee.class).list();
            
            if (employees.isEmpty()) {
                System.out.println("No employees in database");
            } else {
                for (Employee emp : employees) {
                    System.out.printf("ID: %d | Name: %-15s | Dept: %-10s | Salary: %.2f%n",
                        emp.getId(), emp.getName(), emp.getDept(), emp.getSalary());
                }
            }
            
            transaction.commit();
            
            System.out.println("\n✅ DELETE OPERATION COMPLETED!");
            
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