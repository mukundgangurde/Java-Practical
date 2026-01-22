package edu.met.p1;

public class AddressBean {
	String  street;
	String city;
	String state;
	
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	
	@Override
	public String toString() {
		return "AddressBean [street=" + street + ", city=" + city + ", state=" + state + "]";
	}
}
