package edu.met.p1;

public class BankAccount {
	int acNo;
	String acName;
	double balance;
	
	public int getAcNo() {
		return acNo;
	}

	public void setAcNo(int acNo) {
		this.acNo = acNo;
	}

	public String getAcName() {
		return acName;
	}

	public void setAcName(String acName) {
		this.acName = acName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		System.out.println("Inside set balance");
		this.balance = balance;
	}

	public BankAccount(int acNo, String acName, double balance) {
		super();
		this.acNo = acNo;
		this.acName = acName;
		this.balance = balance;
	}

	public BankAccount() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	public String toString() {
		return "BankAccount [acNo=" + acNo + ", acName=" + acName + ", balance=" + balance + "]";
	}
	
	public void deposit(double amt)
	{
		this.balance += amt;
		System.out.println("Deposited");
	}
	
	public void withdraw(double amt)
	{
		if(this.balance-amt >= 0)
		{
			this.balance -= amt;
			System.out.println("Withdraw Successful");
		}
		else
		{
			throw new RuntimeException("Insufficient Funds");
		}
	}
}
