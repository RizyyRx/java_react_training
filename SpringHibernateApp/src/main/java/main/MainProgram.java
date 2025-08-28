package main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import model.User;

public class MainProgram {

	public static void main(String[] args) {
		
		// create user object
		User u1 = new User();
//		u1.setName("Molly");
		
		// create session factory with config
		SessionFactory sf = new Configuration()
				.addAnnotatedClass(model.User.class)
				.configure()
				.buildSessionFactory();
		
		// create session
		Session session = sf.openSession();
		
		//Transaction is required when insert, update, delete is made
		Transaction t1 = session.beginTransaction();
		
//		session.merge(u1); //used for insert and update
		
		u1 = session.get(model.User.class, 5);
		session.remove(u1);
		
		t1.commit();
		
		System.out.println(u1);
//		System.out.println(u1.getId()+" "+u1.getName());
	}
}
