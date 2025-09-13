package com.gl.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test3 {

	
	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("AppContext.xml");
		
		Counter counter = (Counter)context.getBean("protoCounter");
		
		
		counter.printCount();
		counter.printCount();
		System.out.println("we are making the copy of object as this is prototype scope. hence every time new opbject/ new copy.");
		Counter counter2 = context.getBean("protoCounter", Counter.class);
		
		counter2.printCount();
		counter2.printCount();
	}
		
		
}
