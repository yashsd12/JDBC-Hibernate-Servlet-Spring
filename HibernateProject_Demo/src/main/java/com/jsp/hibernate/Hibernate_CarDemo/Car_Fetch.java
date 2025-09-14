package com.jsp.hibernate.Hibernate_CarDemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Car_Fetch {
	public static void main(String[] args) {
		Configuration conn = new Configuration();
		conn.configure();
		conn.addAnnotatedClass(Car.class);
		SessionFactory sf = conn.buildSessionFactory();
		Session session = sf.openSession();
		Transaction tran = session.beginTransaction();
		
		
	Car car  =	session.get(Car.class, 101);
	System.out.println("Car Id: "+car.getCarId());
	System.out.println("Car Model: "+car.getCarModel());
	System.out.println("Car Brand: "+car.getCarBarand());
	System.out.println("Car Price: "+car.getCarPrice());

	System.out.println(car);
		
		tran.commit();
		session.close();
		sf.close();
	}
}
