package com.jsp.hibernate.Hibernate_OneToOne;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
//    	Person person = new Person();
//    	person.setPersonId(101);
//    	person.setPersonName("raghu vamsh");
//    	
//    	Aadhar aadhar = new Aadhar();
//    	aadhar.setAasharId(1);
//    	aadhar.setAadharNo(123456778l);
//    	
    	//Adding the Aadhar Obj into Petson Obj
//    	person.setAadharId(aadhar);
    	
    	//Adding the Person Obj into Aadhar Obj
    //	aadhar.setPerson(person);
    	
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Aadhar.class);
        cfg.addAnnotatedClass(Person.class);
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tran = session.beginTransaction();
        
        Person person  = session.get(Person.class, 101);
        System.out.println(person.getPersonId());
        System.out.println(person.getPersonName());
        System.out.println(person.getAadhar().getAasharId());
        System.out.println(person.getAadhar().getAadharNo());
        System.out.println();
        
  //      session.save(person);
  //      session.save(aadhar);
        
        tran.commit();
        session.close();
        sf.close();
    }
}
