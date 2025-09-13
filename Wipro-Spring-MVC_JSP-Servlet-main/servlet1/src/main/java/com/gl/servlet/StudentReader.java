package com.gl.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class StudentReader extends HttpServlet {
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) {
		
		
		String studentName = request.getParameter("name");
		
		int age = Integer.parseInt(request.getParameter("age"));
		
		String newMobile = request.getParameter("mobile");
		String email = request.getParameter("email");
		
		System.out.println(studentName);
		System.out.println(age);
		System.out.println(newMobile);
		System.out.println(email);
		
		PrintWriter pw;
		
		/*
		try {
			pw= response.getWriter();
			
			pw.write("<html><head><title>studentservlet</title></head><body>");
			pw.write("name: "+ studentName);
			pw.write("age: "+ age );
			pw.write("mobile: "+ newMobile);
			pw.write("email: "+ email);
			pw.write("</body></html>");
			pw.close();
		}catch(IOException e) {
			e.printStackTrace();
		}
		*/
		
		request.setAttribute("name",studentName);
	     request.setAttribute("age",age);
	      request.setAttribute("mobile",newMobile);
	       request.setAttribute("email", email);
	       RequestDispatcher rd = request.getRequestDispatcher("student.jsp");
	       try {
	    	   rd.forward(request, response);
	    	   }
	       catch(ServletException e) {
	    	   e.printStackTrace();
	       }catch(IOException e) {
	    	   e.printStackTrace();
	       }
	       }
	
	
	


}
