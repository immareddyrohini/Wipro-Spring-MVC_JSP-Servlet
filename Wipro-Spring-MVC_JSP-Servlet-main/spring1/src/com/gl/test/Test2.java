package com.gl.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test2 {
	
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("AppContext.xml");
		
		Counter counter = (Counter)context.getBean("myCounter");
		
		
		counter.printCount();
		counter.printCount();
		
		System.out.println("this is of secound bean of same counter class: ");
		Counter counter2 = context.getBean("otherCounter", Counter.class);
		
		counter2.printCount();
		counter2.printCount();
		
		System.out.println("new bean container ");
	}

}
