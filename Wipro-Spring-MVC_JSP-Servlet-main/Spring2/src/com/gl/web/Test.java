package com.gl.web;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Container.class);
		
		Counter counter1 = (Counter)context.getBean("getCounter");
		
		counter1.printCount();
		counter1.printCount();
		
		Counter counter2 = (Counter)context.getBean("getCounter");
		
		counter1.printCount();
		counter1.printCount();
	}

}
