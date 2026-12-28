package hibernate_demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {
		
		Alien a = new Alien();
		a.setId(1);
		a.setName("Akib");
		a.setTech("AI");

		
		SessionFactory factory  = new Configuration()
				.addAnnotatedClass(Alien.class)
				.configure()
				.buildSessionFactory();
		
		Session session = factory.openSession();
		
		Transaction tran = session.beginTransaction();
		
		session.merge(a);
		
		tran.commit();
		
		

	}

}
