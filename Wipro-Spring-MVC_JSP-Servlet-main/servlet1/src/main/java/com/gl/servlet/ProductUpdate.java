package com.gl.servlet;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductUpdate extends HttpServlet{
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) {
		
		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		double price = Double.parseDouble(req.getParameter("price"));
		double discount = Double.parseDouble(req.getParameter("discount"));
		double units = Double.parseDouble(req.getParameter("units"));
		
		try {
			String url = "jdbc:mysql://localhost:3306/wipro_2025_java__web";
			String username = "root";
			String pass = "Tsaiteja@8919";
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection c = DriverManager.getConnection(url,username,pass);
			System.out.println("connection established");
			
			String updateSql = "update product set name = ?, price = ?, discount = ?, units=? where id = ?";
			PreparedStatement ps = c.prepareStatement(updateSql);
			ps.setString(1, name);
			ps.setDouble(2,price);
			ps.setDouble(3, discount);
			ps.setDouble(4,units);
			ps.setInt(5, id);
			
			ps.executeUpdate();
			ps.close();
			c.close();
			
			PrintWriter pw = res.getWriter();
			
			pw.write("<html> <body>");
			pw.write("<h3>Data updated</h3>");
			pw.write("<a href='product-list'>View Products</a>");
			pw.write("</body></html>");
			pw.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
