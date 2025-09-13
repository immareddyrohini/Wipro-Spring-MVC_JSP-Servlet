package com.gl.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	public static void main(String[] args) {
		
		
	ApplicationContext context = new ClassPathXmlApplicationContext("AppContext.xml");
	
	Counter counter = (Counter)context.getBean("myCounter");
	
	
	counter.printCount();
	counter.printCount();
	
	Counter counter2 = context.getBean("myCounter", Counter.class);
	
	counter2.printCount();
	
	System.out.println("new bean container ");
	
ApplicationContext context2 = new ClassPathXmlApplicationContext("AppContext.xml");
	
	Counter counter3 = (Counter)context2.getBean("myCounter");
	
	
	counter3.printCount();
	counter3.printCount();
	
	Counter counter4 = context2.getBean("myCounter", Counter.class);
	
	counter4.printCount();
	
	}

}
