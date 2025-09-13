package com.gl.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;



@Configuration
@ComponentScan("com.gl.web")
public class Container {
	
	
	@Bean
	@Scope(value ="singleton")
   public Counter getCounter() {
		return new Counter();
	}
	
	

}
