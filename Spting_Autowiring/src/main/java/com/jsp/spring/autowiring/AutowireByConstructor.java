package com.jsp.spring.autowiring;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.FileSystemResource;

public class AutowireByConstructor {
	public static void main(String[] args) {
		BeanFactory bf = new XmlBeanFactory(new FileSystemResource("autowire-constructor.xml"));
		Student student =bf.getBean(Student.class);
		System.out.println(student);
		System.out.println(student.getAddress());
	}
}
