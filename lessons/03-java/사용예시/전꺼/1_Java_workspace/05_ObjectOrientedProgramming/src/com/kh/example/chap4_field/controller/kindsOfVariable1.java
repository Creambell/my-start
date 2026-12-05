package com.kh.example.chap4_field.controller;

public class kindsOfVariable1 { // <= 클래스 영역의 시작
	// 클래스 영역에 작성된 변수 : 필드 == 멤버변수 == 전역변수 == 멤버필드 
	
	private int globalNum; // 필드
	
	public void method1(int num) { // <= 메소드 영역의 시작
		// 메소드 영역에서 작성된 변수 : 지역변수 
		// 매개변수도 일종의 지역변수 
		int localNum;
		// 지역 변수는 선언 외에 다시 사용하기 위해서는 반드시 초기화를 해야함
		
		System.out.println(globalNum);
		// 전역 변수는 클래스 전역에서 사용 가능 
		System.out.println(num);
		
	} // <= 메소드 영역의 끝 
	public void method2() {
		globalNum = 10; 
	}
	
	
} // <= 클래스 영역의 끝 
