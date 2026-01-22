package com.example.demo;
//this is Model

public class Hotel {
	int hid;
	String hname;
	String hcity;
	int price;

	public Hotel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Hotel(int hid, String hname, String hcity, int price) {
		super();
		this.hid = hid;
		this.hname = hname;
		this.hcity = hcity;
		this.price = price;
	}
	public int getHid() {
		return hid;
	}
	public void setHid(int hid) {
		this.hid = hid;
	}
	public String getHname() {
		return hname;
	}
	public void setHname(String hname) {
		this.hname = hname;
	}
	public String getHcity() {
		return hcity;
	}
	public void setHcity(String hcity) {
		this.hcity = hcity;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
}
