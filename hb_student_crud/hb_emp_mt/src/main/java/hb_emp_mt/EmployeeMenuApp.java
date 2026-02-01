package hb_emp_mt;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeMenuApp {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("====================================");
        System.out.println("  HIBERNATE EMPLOYEE MANAGEMENT APP ");
        System.out.println("====================================");

        do {
            System.out.println("\n------ MENU ------");
            System.out.println("1. Insert Employee");
            System.out.println("2. View Employee by ID");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. View All Employees");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    insertEmployee(sessionFactory, sc);
                    break;

                case 2:
                    viewEmployee(sessionFactory, sc);
                    break;

                case 3:
                    updateEmployee(sessionFactory, sc);
                    break;

                case 4:
                    deleteEmployee(sessionFactory, sc);
                    break;

                case 5:
                    viewAllEmployees(sessionFactory);
                    break;

                case 0:
                    System.out.println("Exiting application... 👋");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }

        } while (choice != 0);

        sessionFactory.close();
        sc.close();
    }

  
    private static void insertEmployee(SessionFactory sf, Scanner sc) {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Department: ");
        String dept = sc.next();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(name, dept, salary);
        session.save(emp);

        tx.commit();
        session.close();

        System.out.println("✅ Employee inserted with ID: " + emp.getId());
    }

   
    private static void viewEmployee(SessionFactory sf, Scanner sc) {
        Session session = sf.openSession();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            System.out.println("\nEmployee Details:");
            System.out.println("ID     : " + emp.getId());
            System.out.println("Name   : " + emp.getName());
            System.out.println("Dept   : " + emp.getDept());
            System.out.println("Salary : " + emp.getSalary());
        } else {
            System.out.println("❌ Employee not found!");
        }

        session.close();
    }

  
    private static void updateEmployee(SessionFactory sf, Scanner sc) {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            System.out.print("New Name: ");
            emp.setName(sc.next());

            System.out.print("New Dept: ");
            emp.setDept(sc.next());

            System.out.print("New Salary: ");
            emp.setSalary(sc.nextDouble());

            tx.commit();
            System.out.println("✅ Employee updated successfully!");
        } else {
            System.out.println("❌ Employee not found!");
            tx.rollback();
        }

        session.close();
    }


    private static void deleteEmployee(SessionFactory sf, Scanner sc) {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            session.delete(emp);
            tx.commit();
            System.out.println("✅ Employee deleted!");
        } else {
            System.out.println("❌ Employee not found!");
            tx.rollback();
        }

        session.close();
    }


    private static void viewAllEmployees(SessionFactory sf) {
        Session session = sf.openSession();

        System.out.println("\nAll Employees:");
        System.out.println("============================");

        for (Employee emp : session.createQuery("FROM Employee", Employee.class).list()) {
            System.out.printf(
                "ID: %d | Name: %-10s | Dept: %-10s | Salary: %.2f%n",
                emp.getId(), emp.getName(), emp.getDept(), emp.getSalary()
            );
        }

        session.close();
    }
}
