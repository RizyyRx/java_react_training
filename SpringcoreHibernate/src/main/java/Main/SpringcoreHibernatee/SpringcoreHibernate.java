package Main.SpringcoreHibernatee;

import java.util.List;
import java.util.Scanner;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import Model.Course;
import Model.Employee;
import Model.Student;

// Entry of your code
public class SpringcoreHibernate {

    public static void main(String[] args) {

    	Employee obj = new Employee();
    	
        // SessionFactory, Session, configuration
        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Model.Employee.class)
                .addAnnotatedClass(Model.Department.class)
                .configure()
                .buildSessionFactory();

        Session s1 = sf.openSession();
        

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the location");
		String loc = sc.next();
		
//		Query q1 = s1.createQuery("select name from Employee where location like :loc");
//		q1.setParameter("loc", loc);
//		
//		List<Employee> emp1 = q1.getResultList();
		
		Query q1 = s1.createNativeQuery("SELECT name FROM employee WHERE location LIKE ?");
		q1.setParameter(1, loc);

		List<String> empNames = q1.getResultList();
		
		System.out.println(empNames);

    }
}

