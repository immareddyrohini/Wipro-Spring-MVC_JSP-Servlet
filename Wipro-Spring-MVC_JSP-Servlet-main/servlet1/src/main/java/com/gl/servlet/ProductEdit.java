package com.gl.servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductEdit extends HttpServlet {
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) {
		
		int id = Integer.parseInt(req.getParameter("id"));
		
		try {
			
			String url = "jdbc:mysql://localhost:3306/wipro_2025_java__web";
			String username = "root";
			String pass = "Tsaiteja@8919";
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection c = DriverManager.getConnection(url,username,pass);
			
		    String selectSql = "select * from product where id = ? ";
		    PreparedStatement ps = c.prepareStatement(selectSql);
		    
		    ps.setInt(1, id);
		    
		    ResultSet rs = ps.executeQuery();
		    
		    String name = "";
		    double price = 0;
		    double units = 0;
		    double discount = 0;
		    
		    while(rs.next()) {
		    	name = rs.getString("name");
		    	price = rs.getDouble("price");
		    	units = rs.getDouble("units");
		    	discount = rs.getDouble("discount");
		    	
		    }
		    req.setAttribute("id", id);
		    req.setAttribute("name", name);
		    req.setAttribute("price", price);
		    req.setAttribute("units", units);
		    req.setAttribute("discount", discount);
		    
		    RequestDispatcher rd = req.getRequestDispatcher("edit-product.jsp");
		    
		    rd.forward(req, res);
		    
		    
		    
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
	}

}
