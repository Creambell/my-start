package com.kh.variable;

public class B_Constant {
	public void finalConstant() {
		int age = 20;
		final int AGE = 20; //final 예약어 = 상수
		// 상수란 1개의 값을 1번만 저장하는 변수
		
		System.out.println("age : " + age); // 20
		System.out.println("AGE : " + AGE); // 20
		
		age = 10;
		System.out.println("변경 후 age : " + age ); // 10
		
		//AGE = 30;
	}
}
