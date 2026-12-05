package com.kh.variable;

public class A_variable {
	//변수 선언 후 초기화 
	public void declareVariable() {
		//변수 선언 : stack 메모리 영역에 변수 공간 할다 -> 자료형 변수명 ;
		// 1. 논리형 
		boolean isTrue;
		
		// 2. 숫자형
		// 2-1. 정수
		byte bNum;
		short sNum;
		int iNum;
		long lNum;
		// 2-2. 실수
		float fNum;
		double dNum;
		
		// 3. 문자형
		// 3-1. 문자
		char ch;
		// 3-2 문자열
		String str;
		
		// 초기화(대입) : =대입연산자 사용 -> 우측 값이 좌측 공간에 삽입
		isTrue = false;
		
		bNum = 1;
		sNum = 2;
		iNum = 4;
		lNum = 8L;
		
		fNum = 4.0f;
		dNum = 8.0d;
		
		ch = 'g';
		str = "여러 개";
		
		System.out.println(isTrue);
		System.out.println(bNum);
		System.out.println(sNum);
		System.out.println(iNum);
		System.out.println(lNum);
		System.out.println(fNum);
		System.out.println(dNum);
		System.out.println(ch);
		System.out.println(str);
		
	}
	
	// 변수 선언과 동시에 초기화 
	public void initVariable() {
		// 1.논리형
		boolean isTrue = true;
		// 2. 숫자형
		// 2-1. 정수
		byte bNum = 10;
		short sNum = -163;
		int iNum = 230984;
		long lNum = -23894;
		// 2-2. 실수
		float fNum = 3.14f;
		double dNum = 0.0;
		
		// 3. 문자형
		// 3-1. 문자
		char ch ='A';
		// 3-2. 문자열
		String str = "";
		
		System.out.println(isTrue);
		System.out.println(bNum);
		System.out.println(sNum);
		System.out.println(iNum);
		System.out.println(lNum);
		System.out.println(fNum);
		System.out.println(dNum);
		System.out.println(ch);
		System.out.println(str);
		
		
	}
}
