<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

      Name : ${student.name} 
      <br>
      Age : ${student.age}
        <br>
  <c:if test="${student.age >= 18}">
  
     <b>Student is major</b>
  
  
  </c:if>
  
  <c:if test="${student.age < 18}">
  
     <b>Student is minor</b>
  
  
  </c:if>



</body>
</html>