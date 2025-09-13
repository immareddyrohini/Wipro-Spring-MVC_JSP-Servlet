package com.gl.spring;

public class Automobile {
	
	String name;
	String color;
	
	public Automobile(String name, String color) 
	{
		this.name=name;
		this.color = color;
	}
	public Automobile(String name) 
	{
		this.name=name;
		
	}
	public Automobile() 
	{
	
		
	}
	
	public void printDetails() {
		System.out.println("the name: "+this.name + " color is "+ this.color);
	}
	
	

}
