package payroll.service;

import java.time.LocalDate;
import java.time.Year;

import payroll.bean.PayslipBean;
import payroll.dao.PayslipDAO;
import payroll.util.InvalidInputException;

public class Administrator {
	PayslipDAO dao = new PayslipDAO();
	public String addPayslip(PayslipBean payslipBean) throws InvalidInputException {
		if (payslipBean != null && !payslipBean.getEmpid().isEmpty() && !payslipBean.getMonth().isEmpty()
				&& !payslipBean.getYear().isEmpty() && payslipBean.getBasic() != 0.0
				&& payslipBean.getCommutation() != 0.0 && payslipBean.getHrAllowance() != 0.0) {
			if (payslipBean.getMonth().equalsIgnoreCase(LocalDate.now().getMonth().name().substring(0, 3))
					&& Integer.parseInt(payslipBean.getYear())==Year.now().getValue()){
				if (!dao.payslipExists(payslipBean.getEmpid())) {
					payslipBean.setProvidentFund(payslipBean.getBasic() * 0.12);
					double tax;
					if (payslipBean.getBasic() > 84000.0) {
						tax = payslipBean.getBasic() * 0.30;
					} else if (payslipBean.getBasic() >= 42001.0 && payslipBean.getBasic() <= 84000.0) {
						tax = payslipBean.getBasic() * 0.20;
					} else if (payslipBean.getBasic() >= 21001.0 && payslipBean.getBasic() <= 42000.0) {
						tax = payslipBean.getBasic() * 0.10;
					} else
						tax = payslipBean.getBasic() * 0.0;
					payslipBean.setIncomeTax(tax);
					payslipBean.setTotalSalary(payslipBean.getBasic() + payslipBean.getCommutation()
							+ payslipBean.getHrAllowance() + payslipBean.getProvidentFund());
					payslipBean.setPayableAmount(
							payslipBean.getTotalSalary() - payslipBean.getIncomeTax() - payslipBean.getProvidentFund());
					return dao.createPayslip(payslipBean);
				} else {
					return "ALREADY EXISTS";
				}
			} else {
				return "INVALID MONTH OR YEAR";
			}
		} else {
			throw new InvalidInputException();

		}
	}

	public PayslipBean viewPayslip(String empID) {
		return dao.fetchPayslip(empID);
	}
}
