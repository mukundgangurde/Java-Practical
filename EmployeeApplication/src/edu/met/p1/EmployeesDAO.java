package edu.met.p1;

import org.springframework.jdbc.core.JdbcTemplate;

public class EmployeesDAO {
	
	JdbcTemplate jdbcT;
	
	public EmployeesDAO (JdbcTemplate jdbcT) {
		super();
		this.jdbcT = jdbcT;
	}
	
	// method to insert record in table
	void insertRow(EmployeeBean e1) {
		String insertQ = "insert into myemployees values("+e1.getEid()+",'"+e1.getEname()+"','"+e1.getEsalary()+"')";
		jdbcT.update(insertQ);
	}
	
	//method to update a record in table
	void updateRow(EmployeeBean m1)
	{
		String updateQ = "update myemployees set ename = ?, esalary = ? where eid=?";
		jdbcT.update(updateQ,m1.getEname(),m1.getEsalary(),m1.getEid());
	}
}
