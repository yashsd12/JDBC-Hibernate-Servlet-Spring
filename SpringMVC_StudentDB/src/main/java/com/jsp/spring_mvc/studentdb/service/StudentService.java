package com.jsp.spring_mvc.studentdb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.jsp.spring_mvc.studentdb.entity.Student;
import com.jsp.spring_mvc.studentdb.repository.StudentRepository;
@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;

	public ModelAndView addStudent(Student student) {
		
		studentRepository.addStudent(student);
		
		ModelAndView mav=new ModelAndView();
		mav.setViewName("index.jsp");
		return mav;
	}
	
public  ModelAndView displayAllStudent(Student student) {
	
	System.out.println("entered service");
		
	List<Student> slist=studentRepository.displayAllStudent(student);
		
	ModelAndView mav=new ModelAndView();
		
		mav.setViewName("DisplayAll.jsp");
		mav.addObject("studentkey", slist);
		return mav;
	}

public ModelAndView UpdateStudentById(int student) {

	Student st =studentRepository.FindStudentById(student);
	
	ModelAndView mav=new ModelAndView();
	
	mav.setViewName("Update.jsp");
	mav.addObject("studentObject", st);
	return mav;
}

public ModelAndView DeleteStudentById(int student) {
	
	
	studentRepository.DeleteStudentById(student);
	ModelAndView mav=new ModelAndView();
	mav.setViewName("DisplayAll.jsp");
	return mav;
}

public ModelAndView UpdateStudent(Student student) {

	studentRepository.UpdateStudent(student);
	
	ModelAndView mav=new ModelAndView();
	
	mav.setViewName("redirect:display-all-student");

	return mav;
}

}
