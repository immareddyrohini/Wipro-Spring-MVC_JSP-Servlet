package com.gl.spring;

public class Animal {
	
	public void eat() {
		System.out.println("animal is eating");
	}
	
	public void sleep() {
		System.out.println("animal is sleep");
	}
	public void run() throws Exception{
		
		throw new Exception("run faced exception");
		
	}

}
