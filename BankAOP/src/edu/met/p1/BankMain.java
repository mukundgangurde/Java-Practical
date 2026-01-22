package edu.met.p1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BankMain {
	private static ApplicationContext ctx;
	public static void main(String[] args)
	{
		ctx = new ClassPathXmlApplicationContext("AppCtx.xml");
		BankAccount b1 = (BankAccount)ctx.getBean("accountBean");
		System.out.println("Acc No.: " + b1.getAcNo());
		System.out.println("Acc Name.: " + b1.getAcName());
		System.out.println("Acc Balance.: " + b1.getBalance());
		b1.deposit(3000);
		b1.withdraw(1000);
		b1.withdraw(1000);
		b1.withdraw(10000);	//Error
		b1.deposit(3000);
	}
}
