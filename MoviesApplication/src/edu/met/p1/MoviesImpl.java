package edu.met.p1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MoviesImpl {

	private static ApplicationContext ctx;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ctx = new ClassPathXmlApplicationContext("AppCtx.xml");
		//get movies bean Object
		MovieBean m1 = (MovieBean)ctx.getBean("movie");
		// Get the DAO bean object
		MoviesDAO dao = (MoviesDAO)ctx.getBean("moviesDao");
		// insert the record
		//dao.insertRow(m1);
		m1.setMid(101);
		m1.setMtitle("Badlapur Stories");
		m1.setDirector("Omkar");
		//dao.insertRow(m1);
		dao.updateRow(m1);
	}
}
