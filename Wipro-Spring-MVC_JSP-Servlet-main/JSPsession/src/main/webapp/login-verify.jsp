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
         String username = request.getParameter("name");
        String password = request.getParameter("password");
        
        if(username.equals("admin") && password.equals("admin")){
         
         
             session.setAttribute("loginuser", "admin");
             response.sendRedirect("home.jsp");
        	
        }
        else{
        %>
        
             <% response.sendRedirect("login.jsp");%>  
        	
        	<%} %>
        
       
       
       

</body>
</html>