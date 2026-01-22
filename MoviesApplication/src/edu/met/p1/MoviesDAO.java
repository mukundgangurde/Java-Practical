package edu.met.p1;

import org.springframework.jdbc.core.JdbcTemplate;

public class MoviesDAO {
	
	JdbcTemplate jdbcT;
	
	public MoviesDAO (JdbcTemplate jdbcT) {
		super();
		this.jdbcT=jdbcT;
	}
	//method to insert a record in table
	void insertRow(MovieBean m1)
	{
		String insertQ = "insert into mymovies values("+m1.getMid()+",'"+ m1.getMtitle()+"','"+m1.getDirector()+"')";
		jdbcT.update(insertQ);
	}
	
	//method to update a record in table
	void updateRow(MovieBean m1)
	{
		String updateQ = "update mymovies set mname = ?, director = ? where mid=?";
		jdbcT.update(updateQ,m1.getMtitle(),m1.getDirector(),m1.getMid());
	}
}
