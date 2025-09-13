package com.gl.servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.RequestDispatcher;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Movie extends HttpServlet{
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) {
		
		String name = request.getParameter("name");
		double budget = Double.parseDouble(request.getParameter("budget"));
		int length = Integer.parseInt(request.getParameter("length"));
		
		String url = "jdbc:mysql://localhost:3306/wipro_2025_java__web";
		String username = "root";
		String password = "Tsaiteja@8919";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection cn = DriverManager.getConnection(url,username,password);
			System.out.println("connection established successfully");
			
			String insertsql = "insert into movie(name, budget, length) values(?, ?, ?)";
			
			PreparedStatement ps = cn.prepareStatement(insertsql);
			
			ps.setString(1,name);
			ps.setDouble(2, budget);
			ps.setInt(3, length);
			
			ps.execute();
			ps.close();
			
			cn.close();
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		request.setAttribute("name", name);
		request.setAttribute("budget",budget);
		request.setAttribute("length", length);
		
		RequestDispatcher rd =  request.getRequestDispatcher("movieinfo.jsp");
		try {
			rd.forward(request, response);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
