<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<form action="update-product" method="get"> 
<div>
 <label>Id</label>
  <input type="number" value="<%= request.getAttribute("id") %>" name="id" required readonly>
</div>

<div>
  <label>product name</label>
  <input type="text" value="<%= request.getAttribute("name") %>" name="name" required>
</div>

<div>
  <label>product Price</label>
  <input type="number" value="<%= request.getAttribute("price") %>"  name="price" required>
</div>

<div>
  <label>Discount Amount</label>
  <input type="number" value="<%= request.getAttribute("discount") %>"  name="discount" required>
</div>

<div>
  <label>units</label>
  <input type="number" value="<%= request.getAttribute("units") %>"  name="units" required>
</div>

<div>
<button type="submit">update</button>
</div>



</form>

</body>
</html>