package com.gl.servlet;

import java.util.HashMap;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddContact extends HttpServlet {
	
	private static final HashMap<String, String> map = new HashMap<>();

	
	  public void doPost(HttpServletRequest req, HttpServletResponse res) {
		  
		  String name = req.getParameter("name");
		  String number = req.getParameter("number");
		  
		  map.put(name, number);
		  
		  req.setAttribute("contactmap", map);
		  
		  RequestDispatcher rd = req.getRequestDispatcher("details.jsp");
		  
		  try {
			  rd.forward(req, res);
		  }
		  catch(Exception e) {
			  System.out.println(e.getMessage());
		  }
		 
		  
		  
		  
		  
	  }

}
