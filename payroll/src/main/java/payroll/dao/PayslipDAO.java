package payroll.dao;

import org.hibernate.Session;

import payroll.bean.PayslipBean;
import payroll.util.HibernateUtil;

public class PayslipDAO {
      Session session;
      public String createPayslip(PayslipBean payslipBean) {
    	  session=HibernateUtil.getSessionFactory().openSession();
    	  try {
    		  session.getTransaction().begin();
    		  session.persist(payslipBean);
    		  session.getTransaction().commit();
    		  return "SUCCESS";
    	  }catch(Exception e) {
    		  session.getTransaction().rollback();
    		  return "FAIL";
    	  }
    	  finally {
    		  session.close();
    	  }
      }
      public PayslipBean fetchPayslip(String empID) {
    	  session=HibernateUtil.getSessionFactory().openSession();
    	  PayslipBean _payslipBean=session.get(PayslipBean.class, empID);
    	  return _payslipBean;
      }
      public boolean payslipExists(String empID) {
    	  session=HibernateUtil.getSessionFactory().openSession();
    	  PayslipBean _payslipBean=session.get(PayslipBean.class, empID);
    	  if(_payslipBean==null)
    		  return false;
    	  return true;
      }
      
}
