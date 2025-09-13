<%@page import="java.io.PrintWriter"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
           
           
          
           
                      <%
                       String loginUser = (String)session.getAttribute("loginuser");
                       
                       if(loginUser == null){
                    	   response.sendRedirect("login.jsp");
                    	    
                       }
                       else{
                    	   PrintWriter pw = response.getWriter();
                    	   pw.write("testing");
                    	   pw.close();
                       }
                        %>
</body>
</html>