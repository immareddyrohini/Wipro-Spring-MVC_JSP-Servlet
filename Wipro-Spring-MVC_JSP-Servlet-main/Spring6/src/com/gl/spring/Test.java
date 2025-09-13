package com.gl.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("AppContext.xml");
		
		Student student = (Student)context.getBean("student1");
		
		student.printDetails();
		
		Student protoStudent = (Student)context.getBean("student2");
		protoStudent.printDetails();
		
             Student student3 = (Student)context.getBean("student3");
		
		      student3.printDetails();
		
		
		
}

}
