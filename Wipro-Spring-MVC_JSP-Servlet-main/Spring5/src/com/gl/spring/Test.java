package com.gl.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	
	      public static void main(String[] args) {
	    	  
	    	  
	                     ApplicationContext context = new ClassPathXmlApplicationContext("AppContext.xml");
	 
	                      Counter counter1 = (Counter)context.getBean("counter");
	                      
	                      Counter counter2 = context.getBean("counter", Counter.class);
	                      
	                      System.out.println("age is: " +counter2.getAge());
	                      
	                      //System.out.println("age added: " +counter1.addAge());
	                      
	                      //System.out.println("div: "+ counter1.div(10, 0));
	                      
	                      counter2.demoPrint();
	 
	 
	    
	    
	      }
}
