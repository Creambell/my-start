package com.kh.example.chap04_field.controller;

public class KindsOfVariable { // <== 클래스 영역의 시작
	// 클래스 영역에 장석된 변수 : 필드 == 멤버변수 == 전역변수 == 멤버필드
	
	private int globalNum; // 필드
	
	public void method1(int num) { // <-- 메소드 영역의 시작
		// 메소드 영역에서 작성된 변수 : 지역변수
		// 매개변수도 일종의 지역변수
		int localNum;
//		System.out.println(localNum);
		// 지역 변수는 선언 외에 다시 사용하기 위해서는 반드시 초기화를 해야함
		
		System.out.println(globalNum); // 필드는 기본값이 채워지기 때문에 0 으로 값이 나온다.
		// 전역 변수는 클래스 전역에서 사용 가능 (전역에서 "전"이 전체를 뜻하기 때문)
		
		System.out.println(num); // 매개변수는 호출할때 데이터를 넘겨줄테니까. 초기화를 하지 않아도 됨
		// 매개변수 : 지역변수 는 외부에서 입력을 하니까 초기화를 안해줘도 사용이 가능하다.
		
		
	} // <-- 메소드 영역의 끝
	
	public void method2() {
//		localNum = 0;            // method1내에서만 가능해서 불가능.
//		System.out.println(num); // 매개변수는 불가능
		
		globalNum = 10; // 전역변수는 가능
	}
	
	
} // <== 클래스 영역의 끝
