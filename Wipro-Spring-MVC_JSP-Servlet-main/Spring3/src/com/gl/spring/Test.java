package com.gl.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	public static void main(String[] args) {
		
		
		ApplicationContext context = new ClassPathXmlApplicationContext("AppContext.xml");
		
		
		Animal animal1 = (Animal)(context.getBean("animal"));
		animal1.name ="lion";
		animal1.color = "brown";
		animal1.printDetails();
		
		
		Animal animal2 = (Animal)(context.getBean("animal"));
		animal2.name ="tiger";
		animal2.color = "white";
		animal2.printDetails();
		
		
		
	}

}
