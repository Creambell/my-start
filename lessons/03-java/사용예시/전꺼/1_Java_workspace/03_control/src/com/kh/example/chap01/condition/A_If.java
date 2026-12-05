package com.kh.example.chap01.condition;

import java.util.Scanner;

public class A_If {
	public void method1 () {
		// 키보드로 입력한 숫자가 짝수인지 홀수인지 출력
		Scanner sc = new Scanner(System.in);
		System.out.println("숫자 한 개 입력 : ");
		int num = sc.nextInt();
		
		// 짝수인지 판별
		
//		if(num % 2 ==0) {
//			System.out.println("짝수");
//		}
//		if(num % 2 !=0) {
//			System.out.println("짝수");
//		}
		if(num % 2 ==0) {
			System.out.println("짝수");
		}else {	
			System.out.println("홀수");
		}
	}
	public void method2 () {
		// 키보드로 입력한 값이 양수인지 0인지 음수인지 출력
		Scanner sc = new Scanner(System.in);
		System.out.println("양수 한 개 입력 : ");
		int num = sc.nextInt();
		
		if(num > 0) {
			System.out.println("양수");
		} 
		if(num==0) {
			System.out.println(0);
		}
		if(num<0) {
			System.out.println("음수");
		}
		
		if(num > 0) {
			System.out.println("양수");
		} else if(num==0) {
			System.out.println(0);
		} else {
			System.out.println("음수");
		}
	}
	public void method3 () {
		// 주민번호를 받아 남자인지 여자인지 판별
		// 성별을 판단할 수 없다면 "잘못 입력하였습니다" 출력
		Scanner sc = new Scanner(System.in);
		System.out.print("주민번호 입력(-포함) : ");
		String st = sc.nextLine();
		char ch = st.charAt(7); // '1', '2', '3', '4', 그 외
		
		String result;
		if(ch=='1' || ch=='3') {
			result = "남자입니다";
		} else if(ch=='2' || ch=='4') {
			result = "여자입니다";
		} else {
			result = "잘못 입력하였습니다";
		}
		System.out.println(result);
		
//		String result = "잘못 입력하였습니다";
//		if(ch=='1' || ch=='3') {
//			result = "남자입니다";
//		} else if(ch=='2' || ch=='4') {
//			result = "여자입니다";
//		}
	}
	public void method4 () {
		// 성별(M/F)을 사용자에게 입력 받아 남학생인지 여학생인지 출력
		// 출력 결과 예시 : 1. 남학생입니다.
		//				2. 여학생입니다.
		// 				3. 오타입니다.
		Scanner sc = new Scanner(System.in);
		System.out.print("성별(M/F) 입력 : ");
		char ch = sc.nextLine().charAt(0);
		
		String result;
		if(ch=='M' || ch=='m') {
			result = "남학생입니다";
		} else if(ch=='F' || ch=='f') {
			result = "여학생입니다";
		} else {
			result = "오타입니다";
		}
		System.out.println(result);
	}
	public void method5 () {
		// 사용자에게 이름을 입력 받아 본인인지 확인
		// ex. 이름을 입력하세요 : 최민준
		// 본인입니다.
		// ex. 이름을 입력하세요 : 홍길동
		// 본인이 아닙니다.
		// 입력받은 이름이 본인의 이름과 같은지 비교하여 결과 출력 
		Scanner sc = new Scanner(System.in);
		System.out.print("이름을 입력하세요");
		String st = sc.nextLine();
		
		// equals():boolean
		boolean same = st.equals("최민준");
		// if(st.equals("최민준"))
		if(same) {
			System.out.println("본인입니다.");
		} else {
			System.out.println("본인이 아닙니다.");
		} 
	}
}

