package payroll.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import payroll.bean.PayslipBean;
import payroll.service.Administrator;
import payroll.util.InvalidInputException;


@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet  {
	Administrator admin=new Administrator();
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation=request.getParameter("operation");
		if(operation.equals("generate")) {
			String result="";
			try {
				result=generatePayslip(request);
				
			} catch (InvalidInputException e) {
				e.toString();
			}
			if(result.equals("SUCCESS")) {
				response.sendRedirect("success.html");
			}else response.sendRedirect("error.html");
		}
		else if(operation.equals("view")) {
			PayslipBean payslipBean;
			payslipBean=viewPayslip(request);
				request.setAttribute("bean", payslipBean);
			request.getRequestDispatcher("displayPayslip.jsp").forward(request, response);
		}
	}
	public String generatePayslip(HttpServletRequest request) throws InvalidInputException {
		String empId=request.getParameter("id");
		String month=request.getParameter("month");
		String year=request.getParameter("year");
		double basic=Double.parseDouble(request.getParameter("basic"));
		double commutation=Double.parseDouble(request.getParameter("commutation"));
		double hrallowance=Double.parseDouble(request.getParameter("hrallowance"));
		PayslipBean _payslipBean=new PayslipBean();
		_payslipBean.setEmpid(empId);
		_payslipBean.setMonth(month);
		_payslipBean.setYear(year);
		_payslipBean.setBasic(basic);
		_payslipBean.setCommutation(commutation);
		_payslipBean.setHrAllowance(hrallowance);
		return admin.addPayslip(_payslipBean);
	}
	public PayslipBean viewPayslip(HttpServletRequest request) {
		return admin.viewPayslip(request.getParameter("id"));
	}

}
