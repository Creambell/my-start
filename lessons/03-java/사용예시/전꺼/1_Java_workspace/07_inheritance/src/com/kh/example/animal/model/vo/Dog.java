package com.kh.example.animal.model.vo;

public class Dog extends Animal {
	private double height;
	private String hair;
	
	public Dog() {}
	
	public Dog(String name, int age, double height, double weight, String hair) {
		super(name, age, weight);
		this.height = height;
		this.hair = hair;
	}
	
	public void setHeight(double height) {
		this.height = height;
	}
	public double getHeight() {
		return height;
	}
	public void setHair(String hair) {
		this.hair = hair;
	}
	public String getHair() {
		return hair;
	}
	
//	@Override
//	public String inform() {
//		return super.getName() + " " + super.getAge() + " " + height + " " + super.getWeight() + " " + hair;
//	}
	
	@Override
	public String toString() {
		return super.getName() + " " + super.getAge() + " " + height + " " + super.getWeight() + " " + hair;
	}
	
}
