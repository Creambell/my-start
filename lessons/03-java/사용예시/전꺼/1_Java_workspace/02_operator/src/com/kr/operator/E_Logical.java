package com.kr.operator;

import java.util.Scanner;

public class E_Logical {
	public void method1() {
		// 입력한 정수 값이 1~100 사이의 숫자인지 확인
		// = 숫자가 1이상이고 100이하이다.
		// = 숫자가 1(num)이상 그리고 100이하이다.
		// : &&
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 : ");
		int num = sc.nextInt();
		
		System.out.println("1부터 100사이인지 확인 : " + (num > 1 && num < 100 ));
		System.out.println("1부터 100사이인지 확인 : " + (1 < num && num < 100 ));
	}
	
	public void method2() {
		// 입력한 문자 값이 대문자인지 확인
		Scanner sc = new Scanner(System.in);
		
		System.out.print("문자 하나 입력 : ");
		String st1 = sc.nextLine();
		char ch1 = st1.charAt(0);
		System.out.println("영어가 대문자입니까? : " + ('A' <= ch1 && ch1 <= 'Z'));
		
		// 입력한 값이 Y, y인지 확인
		System.out.print("계속 하시겠습니까? 계속하시려면 Y 또는 y를 입력하세요 : ");
		char ch2 = sc.nextLine().charAt(0); // 메소드 체이닝
		System.out.println("계속 하겠다고 했습니까? : " + (ch2 == 'Y' || ch2 == 'y'));
	}
}
