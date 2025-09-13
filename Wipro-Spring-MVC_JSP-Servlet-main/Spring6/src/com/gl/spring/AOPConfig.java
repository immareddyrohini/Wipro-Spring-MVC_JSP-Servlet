package com.gl.spring;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class AOPConfig {
	
	@Before("execution(public * com.gl.spring.Student.printDetails(..))")
	public void beforePrintDetails() {
		System.out.println("this is running before the print details");
	}
	
	@After("execution(public * com.gl.spring.Student.printDetails(..))")
	public void afterPrintDetails() {
		System.out.println("this is running after the print details");
	}
	
	

}
