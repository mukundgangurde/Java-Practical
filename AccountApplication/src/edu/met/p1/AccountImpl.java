package edu.met.p1;
import org.springframework.context.*;
import org.springframework.context.support.*;

public class AccountImpl {
	private static ApplicationContext ctx;
	public static void main(String[] args) {
		ctx = new ClassPathXmlApplicationContext("AppCtx.xml");
		AccountHolder a1 = (AccountHolder)ctx.getBean("AccountHolder");
		System.out.println(a1);
	}
}
