package edu.met.p1;
import org.springframework.context.*;
import org.springframework.context.support.*;

public class MobileImpl {
	public static ApplicationContext ctx;

	public static void main(String[] args) {
		ctx = new ClassPathXmlApplicationContext("MobCtx.xml");
		
		Mobile m1 = (Mobile)ctx.getBean("Mobile");
		System.out.println(m1);
		Mobile m2 = (Mobile)ctx.getBean("Mobile");
		m2.setMobileId(2);
		m2.setBrand("Apple");
		m2.setModel("20 Pro");
		System.out.println(m2);
		System.out.println("After m2");
		System.out.println(m1);
	}

}
