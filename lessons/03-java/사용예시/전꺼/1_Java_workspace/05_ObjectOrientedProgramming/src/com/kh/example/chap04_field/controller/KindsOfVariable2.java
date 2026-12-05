package com.kh.example.chap04_field.controller;

public class KindsOfVariable2 {
	public static int staticNum;
	
	private int testNum = 10;  // static 없는것을 : 인스턴스 변수	: 인스턴스가(객체가) 만들어 져야지만 메모리에 올라가는 애들.
	private static int staticTestNum = 10; // 스태틱 변수 == 클래스 변수(메소드) : 
										   // class명.무엇 으로 나와서 class변수임
	
	
	public void test() { // 인스턴스 메소드 : 인스턴스가(객체가) 만들어 져야지만 메모리에 올라가는 애들.
		testNum++;
		System.out.println("testNum : " + testNum);
		staticTestNum++;
		System.out.println("staticTestNum : " + staticTestNum);
		
	}

}
