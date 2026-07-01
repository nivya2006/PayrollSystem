<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
 <input type="hidden" name="operation" value="view">
 <p>Employee ID:<input type="text" name="id"></p>
 <p><button type="submit">View</button></p>
</form>
</body>
</html>