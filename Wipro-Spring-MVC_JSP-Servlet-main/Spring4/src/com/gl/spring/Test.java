package com.gl.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("AppContext.xml");
		
		Automobile automobile1 = (Automobile)context.getBean("automobile");
		
	      automobile1.printDetails();
	      
	      Automobile automobile2 = (Automobile)context.getBean("automobile2");
			
	      automobile2.printDetails();
	      
	      Automobile automobile3 = (Automobile)context.getBean("automobile3");
			
	      automobile3.printDetails();
	}

}
