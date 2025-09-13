<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
             <h2>welcome to login page</h2>
             <form action="login-verify.jsp" method="post">
               
               <label>User name</label>
               <input type="text" name="name" required>
               <label>Password</label>
               <input type="password" name="password" required>
               
               <button type="submit">login</button>
               
               </form>
</body>
</html>