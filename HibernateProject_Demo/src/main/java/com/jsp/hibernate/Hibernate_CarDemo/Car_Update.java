package com.jsp.hibernate.Hibernate_CarDemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Car_Update {
	public static void main(String[] args) {
		
		
		Configuration conn = new Configuration();
		conn.configure();
		conn.addAnnotatedClass(Car.class);
		SessionFactory sf = conn.buildSessionFactory();
		Session session = sf.openSession();
		Transaction tran = session.beginTransaction();
		
		//fetch
		Car c= session.get(Car.class, 101 );
		c.setCarBarand("xyz");
		
		//update
		session.update(c);
		
		session.save(c);
		tran.commit();
		session.close();
		sf.close();
	}
}
