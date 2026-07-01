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
 <input type="hidden" name="operation" value="generate">
 <p>Employee ID:<input type="text" name="id"></p>
 <p>Month:<input type="text" name="month"></p>
 <p>Year:<input type="text" name="year"></p>
 <p>Basic salary:<input type="text" name="basic"></p>
 <p>Commutation:<input type="text" name="commutation"></p>
 <p>HrAllowance:<input type="text" name="hrallowance"></p>
 <p><button type="submit">generate</button></p>
</form>
</body>
</html>