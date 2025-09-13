package com.gl.spring;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class AOPConfig {
	
	
	
	@Before("execution(public * com.gl.spring.Counter.getAge(..))")
	public void getBefore() {
		System.out.println("this is calling before you get age");
	}
	
	@After("execution(public * com.gl.spring.Counter.*(..))")
	public void getAfter() {
		System.out.println("this is calling after you get age");
	}
	
	@Before("execution(public * com.gl.spring.Counter.*(..))")
	public void getBeforeAll() {
		System.out.println("this is calling before.");
	}
	
	@AfterThrowing("execution(public * com.gl.spring.Counter.*(..))")
	public void afterThrow() {
		System.out.println("thowing after the exception.");
	}
	

}
