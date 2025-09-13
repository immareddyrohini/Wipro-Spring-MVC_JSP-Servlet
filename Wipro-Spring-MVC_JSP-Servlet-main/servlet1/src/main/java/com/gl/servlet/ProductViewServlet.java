package com.gl.servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.RequestDispatcher;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



public class ProductViewServlet extends HttpServlet {
	
	public void service(HttpServletRequest request, HttpServletResponse response) {
		
		try {
			String url = "jdbc:mysql://localhost:3306/wipro_2025_java__web";
			String username = "root";
			String password = "Tsaiteja@8919";
			
                    Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection cn = DriverManager.getConnection(url,username,password);
			System.out.println("connection established successfully");
			
			String selectSql = "select * from product";
			
		     Statement st = cn.createStatement();
		
		     ResultSet rs = st.executeQuery(selectSql);
		
		     request.setAttribute("resultset", rs);
		     
		     RequestDispatcher rd = request.getRequestDispatcher("product-list.jsp");
		     
		     rd.forward(request, response);
				
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
 
}
