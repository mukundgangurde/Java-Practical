package edu.met.p1;

public class StudentBean {
	int rollNo;
	String name;
	AddressBean address;
	
	public StudentBean(int rollNo, String name, AddressBean address) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.address = address;
	}
	
	public void init() throws Exception
	{
		System.out.println("Init called");
	}
	public void destroy() throws Exception
	{
		System.out.println("Destroy called");
	}
	@Override
	public String toString() {
		return "StudentBean [rollNo=" + rollNo + ", name=" + name + ", address=" + address + "]";
	}
	
}
