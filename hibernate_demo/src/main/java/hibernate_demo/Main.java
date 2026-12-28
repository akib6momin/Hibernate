package hibernate_demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {

		
		SessionFactory factory  = new Configuration()
				.addAnnotatedClass(Alien.class)
				.configure()
				.buildSessionFactory();
		
		Session session = factory.openSession();
		
		
//		Alien a = session.byId(Alien.class).getReference(1);   lazy fetching 
		
		Alien a = session.find(Alien.class, 102);
		
		System.out.println(a);
		

	}

}
