package edu.met.p1;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class BankAspect {
	@Pointcut("execution(* edu.met.p1.BankAccount.get*())")
	void getPointCut()
	{
		
	}
	
	//use the point cut - advice
	@Before("getPointCut()")
	public void beforeAdvice()
	{
		System.out.println("Before getter");
	}
	
	//after Advice - after deposit
	@After("execution(* edu.met.p1.BankAccount.deposit(..))")
	public void afterAdvice()
	{
		System.out.println("After Deposit");
	}
	
	//After Throwing Advice - After Throwing deposit
	@AfterThrowing("execution(* edu.met.p1.BankAccount.withdraw(..))")
	public void afterThrowingAdvice()
	{
		System.out.println("After Throwing exception in withdraw");
	}
	
	//After Returning Advice - After Returning deposit
	@AfterReturning("execution(* edu.met.p1.BankAccount.withdraw(..))")
	public void afterReturningAdvice()
	{
		System.out.println("After Returning withdraw");
	}
	
	@Around("execution(* edu.met.p1.BankAccount.setBalance(..))")
	public void aroundMethod(ProceedingJoinPoint jp) throws Throwable
	{
		System.out.println("Before method: " + jp.getSignature());
		Object res = jp.proceed();
		System.out.println("After method: " + jp.getSignature());
	}
}
