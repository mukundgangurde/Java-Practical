package edu.met.p1;

public class LoginBean {
	String userName;
	String password;
	
	public LoginBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public boolean authenticate()
	{
		if(this.userName.equals("Mukund") && this.password.equals("mukund1234"))
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
}
