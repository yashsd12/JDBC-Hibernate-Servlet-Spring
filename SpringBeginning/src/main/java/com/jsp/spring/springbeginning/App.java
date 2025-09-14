package com.jsp.spring.springbeginning;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.FileSystemResource;

public class App 
{
    public static void main( String[] args )
    {
        BeanFactory bf = new XmlBeanFactory(new FileSystemResource("Spring.xml"));
        Student s = bf.getBean(Student.class);
        s.learn();
    }
}
