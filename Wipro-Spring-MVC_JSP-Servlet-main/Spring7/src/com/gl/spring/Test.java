package com.gl.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
                         public static void main(String[] args) {
	
	                    ApplicationContext context = new ClassPathXmlApplicationContext("AppContext.xml");
	                    
	                    
	                    Animal animal = (Animal)context.getBean("animal");
	                    
	                    //animal.eat();
	                    //animal.sleep();
	                    try
	                    {
	                    animal.run();
	                    }
	                    catch(Exception e) {
	                    	e.printStackTrace();
	                    }
	
                   }
}
