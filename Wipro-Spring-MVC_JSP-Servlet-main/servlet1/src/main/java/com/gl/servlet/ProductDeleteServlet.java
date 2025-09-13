package com.gl.servlet;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProductDeleteServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) {
		
		
		try {
		int id = Integer.parseInt(request.getParameter("id"));
		
		String url = "jdbc:mysql://localhost:3306/wipro_2025_java__web";
		String username = "root";
		String password = "Tsaiteja@8919";
		
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                Connection cn = DriverManager.getConnection(url,username,password);
                
                String deleteSql = "delete from product where id = ?";
                
                PreparedStatement ps = cn.prepareStatement(deleteSql);
                
                ps.setInt(1, id);
                
                ps.execute();
                
                PrintWriter pw = response.getWriter();
                
                pw.write("<html> <body>");
                pw.write("<h4>Data Deleted</h2>");
                
                pw.write("<a href='product-list'>view products</a>");
                
		         pw.write("</body> </html>");
		
		
		}catch(Exception ex) {
			System.out.println(ex.getMessage());
		}
		
		
	}

}
