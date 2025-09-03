package com;

public class Car {
	private String brand;
	private int price;
	private String color;
	private boolean isAirBag;
	private String model;
	public Car(String brand, int price, String color, boolean isAirBag, String model) {
		super();
		this.brand = brand;
		this.price = price;
		this.color = color;
		this.isAirBag = isAirBag;
		this.model = model;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public boolean getisAirBag() {
		return isAirBag;
	}
	public void setisAirBag(boolean isAirBag) {
		this.isAirBag = isAirBag;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	} 

}
