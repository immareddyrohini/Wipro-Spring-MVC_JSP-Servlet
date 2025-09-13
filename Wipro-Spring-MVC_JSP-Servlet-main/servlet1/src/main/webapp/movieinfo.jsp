<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table border="1">
 <tr>
 <th>movie-name</th>
 <th>budget</th>
 <th>length</th>
 </tr>
 
 <tr>
 <td><%= request.getAttribute("name") %></td>
 <td><%= request.getAttribute("budget") %></td>
 <td><%= request.getAttribute("length") %></td>
 </tr>

</table>
</body>
</html>