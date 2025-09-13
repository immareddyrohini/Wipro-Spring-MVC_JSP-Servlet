<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
                  <form action="animal" method="post">
                     <label>name</label>
                        <input type="text" name="name" required/>
                      <label>age</label>
                        <input type="number" name="age" required/>
                       <label>color</label>
                          <select name="color" >
                                <option value="brown"> brown</option>
                                 <option value="black"> black</option>
                                 <option value="white">white</option>
                          </select>
                          
                          <button type="submit">submit </button>
                        
                      </form>
</body>
</html>