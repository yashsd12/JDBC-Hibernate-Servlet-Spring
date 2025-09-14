package com.jsp.hibernate.Hibernate_ManyToOne;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

class App 
{
    public static void main( String[] args )
    {
    	Company c =new Company();
    		c.setCompanyId(1);
    		c.setCompanyName("Amazon");
    		
    	Employee e1 = new Employee();
    		e1.setEmployeeId(101);
    		e1.setEmployeeName("Ravi");
    		e1.setEmployeeSalary(25000);
    		
    	Employee e2 = new Employee();
    		e2.setEmployeeId(102);
    		e2.setEmployeeName("Aman");
    		e2.setEmployeeSalary(75000);
    		
    //Adding Employee obj into Company obj
    	List<Employee> elist = new ArrayList<Employee>();
    		elist.add(e1);
    		elist.add(e2);
    	c.setEmployees(elist);
    	
       Configuration cfg = new Configuration();
       cfg.configure();
       cfg.addAnnotatedClass(Company.class);
       cfg.addAnnotatedClass(Employee.class);
       SessionFactory sf = cfg.buildSessionFactory();
       Session session = sf.openSession();
       Transaction tran = session.beginTransaction();
       
       session.save(c);
       session.save(e1);
       session.save(e2);
       
       tran.commit();
       session.close();
       sf.close();
    }
}

