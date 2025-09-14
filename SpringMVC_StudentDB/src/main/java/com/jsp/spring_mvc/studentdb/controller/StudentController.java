package com.jsp.spring_mvc.studentdb.controller;

import java.util.List;

import org.hibernate.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.jsp.spring_mvc.studentdb.entity.Student;
import com.jsp.spring_mvc.studentdb.service.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	@RequestMapping(value = "/add-student",method = RequestMethod.POST)
	public ModelAndView addStudent(Student student) {
		return studentService.addStudent(student);
	}
	

	@RequestMapping(value = "/display-all-student",method = RequestMethod.GET)
	public ModelAndView displayAllStudent(Student student) {
		
		return studentService.displayAllStudent(student);
	}
	
	@RequestMapping(value = "/update-by-id",method = RequestMethod.GET)
	public ModelAndView UpdateAllStudent(@RequestParam int StudentId) {
		
		return studentService.UpdateStudentById(StudentId);
	}
	
	@RequestMapping(value = "/Delete-by-id",method = RequestMethod.GET)
	public ModelAndView DeleteStudentById(@RequestParam int StudentId) {
		
		return studentService.DeleteStudentById(StudentId);
	}
	@RequestMapping(value = "/update-student",method = RequestMethod.POST)
	public ModelAndView UpdateStudent(Student student) {
		return studentService.UpdateStudent(student);
	}

}
