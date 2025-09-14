package com.jsp.hibernate.Hibernate_CarDemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.jsp.hibernate.HibernateProject_Demo.Bike;

public class Car_Insert {
public static void main(String[] args) {
	
	Car c1 = new Car();
	c1.setCarBarand("civic");
	c1.setCarId(101);
	c1.setCarModel("Honda");
	c1.setCarPrice(1200000);
	
	Car c2 = new Car();
	c2.setCarBarand("creta");
	c2.setCarId(102);
	c2.setCarModel("Hyundai");
	c2.setCarPrice(2700000);
	
	Configuration conn = new Configuration();
	conn.configure();
	conn.addAnnotatedClass(Car.class);
	SessionFactory sf = conn.buildSessionFactory();
	Session session = sf.openSession();
	Transaction tran = session.beginTransaction();
	
	//session.save(c1);
	session.save(c2);
	
	tran.commit();
	session.close();
	sf.close();
}
}
