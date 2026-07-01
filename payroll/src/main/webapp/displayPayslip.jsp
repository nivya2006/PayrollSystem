<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="payroll.bean.PayslipBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    PayslipBean bean=(PayslipBean)request.getAttribute("bean");
   if(bean==null){
	   out.print("<h1>No matching schedules exists!Please try again!");
   }
   else{
	   out.print("<table border='1'><tr><th>EMPID</th><th>MONTH</th><th>YEAR</th><th>BASIC</th><th>COMMUTATION</th><th>HRALLOWANCE</th><th>PROVIDENTFUND</th><th>TOTAL_SALARY</th><th>INCOME_TAX</th><th>PAYABLE_AMOUNT</th><tr>");
		  out.print("<tr>");
		  out.print("<td>"+bean.getEmpid()+"</td>");
		  out.print("<td>"+bean.getMonth()+"</td>");
		  out.print("<td>"+bean.getYear()+"</td>");
		  out.print("<td>"+bean.getBasic()+"</td>");
		  out.print("<td>"+bean.getCommutation()+"</td>");
		  out.print("<td>"+bean.getHrAllowance()+"</td>");
		  out.print("<td>"+bean.getProvidentFund()+"</td>");
		  out.print("<td>"+bean.getTotalSalary()+"</td>");
		  out.print("<td>"+bean.getIncomeTax()+"</td>");
		  out.print("<td>"+bean.getPayableAmount()+"</td>");
		  out.print("</tr>");
		   
      }
	   out.print("</table>");
   %>
</body>
</html>