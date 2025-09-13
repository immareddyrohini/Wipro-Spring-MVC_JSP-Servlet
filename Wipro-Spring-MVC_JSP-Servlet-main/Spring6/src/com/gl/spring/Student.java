package com.gl.spring;

public class Student {
	
	String name;
	String gender;
	int age;
	int examNumber;
	
	public Student(String name, String gender, int age, int examNumber) {
		this.name = name;
		this.gender = gender;
		this.age = age;
		this.examNumber = examNumber;
	}
	
	public Student(String name,  int examNumber) {
		this.name = name;
		
		this.examNumber = examNumber;
	}
	
	public Student() {
		
	}
	
	public void printDetails() {
		System.out.println("student name: "+this.name + " gender :" + this.gender + " age: "+ this.age + " examNumber :"+ this.examNumber);
	}

}
