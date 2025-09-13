package com.gl.spring;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class AOPConfig {
	
	@Before("execution(public * com.gl.spring.Animal.*(..))")
	public void beforeMethods() {
		System.out.println("this is called before the methods");
	}
	
	@After("execution(public * com.gl.spring.Animal.*(..))")
	public void afterMethods() {
		System.out.println("this is called after the methods");
	}
	
	@AfterThrowing("execution(public * com.gl.spring.Animal.run(..))")
	public void onlyRun() {
		System.out.println("it will run for run throw");
	}
	

}
