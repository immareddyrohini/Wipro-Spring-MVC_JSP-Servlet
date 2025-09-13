package com.gl.web;

import java.io.PrintWriter;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Student extends HttpServlet {
	
	public void service(HttpServletRequest request, HttpServletResponse response) {
		
		PrintWriter pw;
		
		try {
			pw = response.getWriter();
			pw.write("i am student");
			
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}
	

}
