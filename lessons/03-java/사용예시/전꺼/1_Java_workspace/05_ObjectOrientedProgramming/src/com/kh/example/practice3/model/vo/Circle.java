package com.kh.example.practice3.model.vo;

public class Circle {
	public static final double PI = 3.14;
	private static int radius = 1;
	
	public void incrementRadius() {
		radius++;
	}
	public void getAreaOfCircle() { // 넓이
		System.out.println(PI*radius*radius);
	}
	public void getSizeOfCircle() { // 둘레
		System.out.println(2*PI*radius);
	}	
}
