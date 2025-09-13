<%@page import= "java.sql.ResultSet" %>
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
   ResultSet rs = (ResultSet)request.getAttribute("resultset");
%>


<table border="1">
  <thead>
      <tr>

         <th>Id</th>
         <th>name</th>
         <th>price</th>
          <th>discount</th>
          <th>unit</th>
          <th>delete</th>
          <th>Update</th>
       </tr>
      </thead>
      <tbody>
      <% while(rs.next()) { 
      %>
           <tr>
           <td><%= rs.getInt("id") %></td>
           <td><%= rs.getString("name") %></td>
           <td><%= rs.getDouble("price") %></td>
           <td><%= rs.getDouble("discount") %></td>
           <td><%= rs.getDouble("units") %></td>
           <td><a href="delete-product?id=<%=rs.getInt("id") %>">Delete</a></td>
           <td><a href="edit-product?id=<%=rs.getInt("id") %>">Edit</a></td>
           </tr>
      
      <% } %>
      </tbody>

</table>
</body>
</html>