package edu.met.p1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeesImpl {

	private static ApplicationContext ctx;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ctx = new ClassPathXmlApplicationContext("AppCtx.xml");
		//get movies bean Object
		EmployeeBean m1 = (EmployeeBean)ctx.getBean("employee");
		// Get the DAO bean object
		EmployeesDAO dao = (EmployeesDAO)ctx.getBean("employeesDao");
		// insert the record
//		dao.insertRow(m1);
//		m1.setEid(101);
//		m1.setEname("Jay");
//		m1.setEsalary(400000);
//		dao.insertRow(m1);
//		
//		m1.setEid(102);
//		m1.setEname("Omkar");
//		m1.setEsalary(500000);
//		dao.insertRow(m1);
//		
//		m1.setEid(103);
//		m1.setEname("Nimish");
//		m1.setEsalary(450000);
//		dao.insertRow(m1);
//		
//		m1.setEid(104);
//		m1.setEname("Aniket");
//		m1.setEsalary(550000);
//		dao.insertRow(m1);
//		
//		m1.setEid(105);
//		m1.setEname("Altamash");
//		m1.setEsalary(500000);
//		dao.insertRow(m1);
//		
//		m1.setEid(106);
//		m1.setEname("Bhavesh");
//		m1.setEsalary(500000);
//		dao.insertRow(m1);
		
		m1.setEid(106);
		m1.setEname("Sumit");
		m1.setEsalary(520000);
		dao.updateRow(m1);
	}

}
