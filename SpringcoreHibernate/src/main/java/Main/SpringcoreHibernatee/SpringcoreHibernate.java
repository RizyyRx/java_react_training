package Main.SpringcoreHibernatee;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import Model.Course;
import Model.Student;

// Entry of your code
public class SpringcoreHibernate {

    public static void main(String[] args) {
    	
    	Student s1 = new Student();
    	Course c1 = new Course();
    	
    	s1.setStudentName("Rizwan");
    	c1.setTitle("Java");
    	
    	Course c2 = new Course();
    	c2.setTitle("Python");
    	
    	s1.getCourses().add(c1);
    	s1.getCourses().add(c2);

        // SessionFactory, Session, configuration
        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Model.Student.class)
                .addAnnotatedClass(Model.Course.class)
                .configure()
                .buildSessionFactory();

        Session ses1 = sf.openSession();
        

        // create, delete, update, insert
        Transaction t1 = ses1.beginTransaction();
        ses1.save(c1);
        ses1.save(c2);
        ses1.save(s1);

        t1.commit();
        
        System.out.println();
    }
}

