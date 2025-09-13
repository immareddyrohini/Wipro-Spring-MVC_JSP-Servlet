package com.gl.web;
	
	import java.io.PrintWriter;

	import javax.servlet.http.HttpServlet;
	import javax.servlet.http.HttpServletRequest;
	import javax.servlet.http.HttpServletResponse;

	public class Animal extends HttpServlet {
		
		public void doPost(HttpServletRequest request, HttpServletResponse response) {
			
			String name = request.getParameter("name");
			int age = Integer.parseInt(request.getParameter("age"));
			String color = request.getParameter("color");
			response.setContentType("text/html");
			
			PrintWriter pw;
			
			try {
				pw = response.getWriter();
				pw.write(name);
				pw.write(age);
				pw.write(color);
			}catch(Exception e) {
				e.printStackTrace();
			}
			
		}

	}



