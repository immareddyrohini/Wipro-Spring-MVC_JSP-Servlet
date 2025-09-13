package com.gl.spring;

public class Counter {
	
	int age;
	
	public Counter(int age){
		this.age = age;
	}
	
	public Counter() {
		
	}
	
	public int addAge() {
		
		return age++;
	}
	
	public int subAge() {
		return age--;
	}
	
	public int getAge() {
		return age;
	}
	
	public int div(int a , int b) {
		return a/b;
	}
	
	public void demoPrint() {
		System.out.println("this is just demo");
	}

}
