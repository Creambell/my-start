package com.kh.example.chap02_Wrapper.controller;

public class WrapperController {
	public void method() {
		// boxing : 기본 자료형을 객체로 변환하는 것
		// unboxing : 객체를 기본 자료형으로 변환하는 것 
		int num1 = 10;
		Integer integer1 = new Integer(num1); // boxing
		int num2 = integer1.intValue(); // unboxing
		
		// JDK1.5 -> auto Boxing, auto unBoxing
		Integer integer2 = num1; // auto Boxing
		int num3 = integer2; // auto unBoxing
		
		
	}
}
