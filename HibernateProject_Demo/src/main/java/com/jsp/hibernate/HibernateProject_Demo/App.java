package com.jsp.hibernate.HibernateProject_Demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {	
    	Bike b1 = new Bike();
    	b1.setBikeBarand("yamaha");
    	b1.setBikeId(101);
    	b1.setBikeModel("rx100");
    	b1.setBikePrice(90000);
    	
    	Bike b2 = new Bike();
    	b1.setBikeBarand("royal enfild");
    	b1.setBikeId(102);
    	b1.setBikeModel("himalayan 450");
    	b1.setBikePrice(300000);
    	
       Configuration conn = new Configuration();
       conn.configure();
       conn.addAnnotatedClass(Bike.class);
       SessionFactory sf = conn.buildSessionFactory();
       Session session =sf.openSession();
       Transaction tran = session.beginTransaction();
       
       session.save(b1);
       session.save(b2);
       
       tran.commit();
       session.close();
       sf.close();
       
    }
}
