package com.jsp.hibernate_manytomany_bidirectional;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	Student s1=new Student();
    	s1.setStudentId(101);
    	s1.setStudentName("Ram");
    	
    	Student s2=new Student();
    	s2.setStudentId(102);
    	s2.setStudentName("Pavan");
    	
    	Course c1 = new Course();
    	c1.setCourseId(1);
    	c1.setCourseName("java");
    	c1.setCourseFee(10000);
    	
    	Course c2 = new Course();
    	c2.setCourseId(2);
    	c2.setCourseName("html");
    	c2.setCourseFee(5000);
    	
    	//Adding courses into Student
    	List<Course> clist = new ArrayList<Course>();
    	clist.add(c1);
    	clist.add(c2);
    	s1.setCourses(clist);
    	s2.setCourses(clist);
    	
    	//Adding students into courses
    	List<Student> slist = new ArrayList<Student>();
    	slist.add(s1);
    	slist.add(s2);
    	c1.setStudents(slist);
    	c1.setStudents(slist);
    	
    	Configuration cfg = new Configuration().configure()
    			.addAnnotatedClass(Student.class)
    			.addAnnotatedClass(Course.class);
    	SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tran = session.beginTransaction();
        
       session.save(s1);
       session.save(s2);
       session.save(c1);
       session.save(c2);
        
        tran.commit();
        session.close();
        sf.close();
    			
    }
}

