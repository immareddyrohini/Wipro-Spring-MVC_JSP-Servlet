package com.gl.servlet;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class MovieViewServlet extends HttpServlet {
	
	public void service(HttpServletRequest request, HttpServletResponse respose) {
		
		try {
			
			String url = "jdbc:mysql://localhost:3306/wipro_2025_java__web";
			String username = "root";
			String password = "Tsaiteja@8919";
			
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    
                    Connection cn = DriverManager.getConnection(url,username,password);
                    
                    String selectSql = "select * from movie";
                    
                    Statement st = cn.createStatement();
                    
                    ResultSet rs = st.executeQuery(selectSql);
                    
                    request.setAttribute("resultset", rs);
                    
                    RequestDispatcher rd = request.getRequestDispatcher("movie-info.jsp");
                    rd.forward(request, respose);
                    
                    st.close();
                    
                    cn.close();
                    
                    
                    
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
}
