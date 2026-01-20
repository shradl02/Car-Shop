package com.carshop.model;

public class Car {

	    private String carName;
	    private String company;
	    private int modelYear;
	    private double price;
	    private String status;
	    private int carId;
	    
	    
		public int getCarId() {
			return carId;
		}
		public void setCarId(int carId) {
			this.carId = carId;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getCarName() {
			return carName;
		}
		public void setCarName(String carName) {
			this.carName = carName;
		}
		public String getCompany() {
			return company;
		}
		public void setCompany(String company) {
			this.company = company;
		}
		public int getModelYear() {
			return modelYear;
		}
		public void setModelYear(int modelYear) {
			this.modelYear = modelYear;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
}
