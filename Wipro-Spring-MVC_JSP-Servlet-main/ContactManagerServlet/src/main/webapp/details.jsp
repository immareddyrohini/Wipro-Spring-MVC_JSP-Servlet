<%@page import="java.util.HashMap"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contact Details</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" 
  rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
  
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
   integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>
</head>
<body>
	
	<div class="container mt-5">
	
	 <div class= "row justify-content-center">
	 <div class="col-md-6 col-sm-6 col-12">
	<% 
	HashMap<String, String> map = (HashMap<String,String>)request.getAttribute("contactmap");
	 
	 if (map != null && !map.isEmpty()) {
	%>
		
		<table class="table table-bordered">
			 <thead>
			    <tr>
			       <th>Name</th>
			       <th>Number</th>
			     </tr>
			   </thead>
			   <tbody>
			       <% for(String name : map.keySet()){ %>
       
                           <tr>
                           <td><%= name %></td>
                           <td><%= map.get(name)%></td>
                           </tr>
                           
                        <% } %>
                        
                   </tbody>
                 </table>
               
       <% 
	 } else {
		 
	%>
	
	<p>No contacts available</p>
	
     <% } %>
      
     
	
	 </div>
   </div>
</div>

</body>
</html>