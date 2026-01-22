package edu.met.p1;
import org.springframework.context.*;
import org.springframework.context.support.*;

public class StudentImpl {

	private static ConfigurableApplicationContext ctx;
	public static void main(String[] args) {
		ctx = new ClassPathXmlApplicationContext("AppCtx.xml");
		StudentBean s1 = (StudentBean)ctx.getBean("Student");
		System.out.println(s1);
		ctx.close();
	}

}
