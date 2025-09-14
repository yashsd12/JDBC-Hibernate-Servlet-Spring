package com.jsp.spring_mvc.studentdb.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.*;

import org.springframework.stereotype.Repository;

import com.jsp.spring_mvc.studentdb.entity.Student;
@Repository
public class StudentRepository {
	
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("mysql-config");
	

	public void addStudent(Student student) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		em.persist(student);
		
		et.commit();
		em.close();
	}
	
	public List<Student> displayAllStudent(Student student) {
		System.out.println("entered repo");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query = em.createQuery("from Student" );
		List<Student> list= query.getResultList();
		
		
//		em.persist(student);
		
		et.commit();
		em.close();
		System.out.println("entered repo2");
		return list;
		
	}
	public Student FindStudentById(int studentId) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		System.out.println("repos1");
		Student student=em.find(Student.class, studentId);
		
		et.commit();
		em.close();
		System.out.println("repos2");
		return student;
	}
	
	public void DeleteStudentById(int student) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Student st=em.find(Student.class, student);
		em.remove(st);
		
		et.commit();
		em.close();
		
		
	}
	
	public void UpdateStudent(Student student) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		em.merge(student);
		
		et.commit();
		em.close();
		
		
	}

}
