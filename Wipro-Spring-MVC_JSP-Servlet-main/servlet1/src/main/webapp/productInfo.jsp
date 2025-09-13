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
<th>ProductName</th>
<th>Price</th>
<th>Discount</th>
<th>units</th>
<th>ActualPrice</th>
</tr>
<tr>
<td><%=request.getAttribute("name") %></td>
<td><%=request.getAttribute("price") %></td>
<td><%=request.getAttribute("discount") %></td>
<td><%=request.getAttribute("units") %></td>
<td><%=request.getAttribute("totalPrice") %></td>
</tr>

</table>

</body>
</html>