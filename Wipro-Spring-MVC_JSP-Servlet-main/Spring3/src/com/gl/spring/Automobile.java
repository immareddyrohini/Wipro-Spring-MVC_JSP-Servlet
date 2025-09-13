package com.gl.spring;

public class Automobile {
	
	String name;
	String color;
	
	Automobile(String name, String color){
		this.name = name;
		this.color = color;
	}

	
	public void printDetails() {
		System.out.println("name: "+ this.name + " color: "+ this.color);
	}
}
