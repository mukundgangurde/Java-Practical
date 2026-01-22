//Design mobile class with 3 Attributes mobileId, brand & model
//Develop a Spring application to implement mobile class

package edu.met.p1;

public class Mobile {
	private int mobileId;
	private String brand;
	private String model;
	
	public int getMobileId() {
		return mobileId;
	}
	public void setMobileId(int mobileId) {
		this.mobileId = mobileId;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	
	@Override
	public String toString() {
		return "Mobile [mobileId=" + mobileId + ", brand=" + brand + ", model=" + model + "]";
	}
	
}
