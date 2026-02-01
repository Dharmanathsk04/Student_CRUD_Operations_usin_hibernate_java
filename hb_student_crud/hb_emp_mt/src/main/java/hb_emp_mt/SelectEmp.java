package hb_emp_mt;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SelectEmp {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Employee emp = session.get(Employee.class, 1);

        if (emp != null) {
            System.out.println("ID     : " + emp.getId());
            System.out.println("Name   : " + emp.getName());
            System.out.println("Dept   : " + emp.getDept());
            System.out.println("Salary : " + emp.getSalary());
        } else {
            System.out.println("Employee not found");
        }

        session.close();
        sf.close();
    }
}
