package com.gl.servlet;
import java.sql.SQLException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductServlet extends HttpServlet{
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) {
		
		String name = request.getParameter("name");
		double price = Integer.parseInt(request.getParameter("price"));
		double discount = Integer.parseInt(request.getParameter("discount"));
		double units = Integer.parseInt(request.getParameter("units"));
		
		double newPrice = price-discount;
		double totalPrice = newPrice*units;
		
		
		String url = "jdbc:mysql://localhost:3306/wipro_2025_java__web";
		String username = "root";
		String password = "Tsaiteja@8919";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url,username,password);
			System.out.println("connection established successfully");
			String insertsql = "insert into product (name, price,discount,units) values(?, ?, ?,?)";
			PreparedStatement ps = con.prepareStatement(insertsql);
			
			ps.setString(1, name);
			ps.setDouble(2, price);
			ps.setDouble(3, discount);
			ps.setDouble(4, units);
			
			ps.execute();
			
			ps.close();
			con.close();
			
			
		}catch(SQLException e) {
			e.printStackTrace();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		request.setAttribute("name", name);
		request.setAttribute("units", units);
		request.setAttribute("price", price);
		request.setAttribute("discount", discount);
		
		request.setAttribute("totalPrice", totalPrice);
		
		RequestDispatcher rd = request.getRequestDispatcher("productInfo.jsp");
		
		try {
			rd.forward(request, response);
		}catch(ServletException e) {
	    	   e.printStackTrace();
	       }catch(IOException e) {
	    	   e.printStackTrace();
	       }
		
		
		
	}

}
