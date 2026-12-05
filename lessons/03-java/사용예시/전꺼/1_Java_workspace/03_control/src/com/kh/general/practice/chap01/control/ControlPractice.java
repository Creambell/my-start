package com.kh.general.practice.chap01.control;

import java.util.Scanner;

public class ControlPractice {
	public void practice1()	{
		Scanner sc = new Scanner(System.in);
		System.out.println("1. 입력");
		System.out.println("2. 수정");
		System.out.println("3. 조회");
		System.out.println("4. 삭제");
		System.out.println("7. 종료");
		System.out.print("메뉴 번호를 입력하세요 : ");
		int num = sc.nextInt();
		

		switch (num) {
		case 1:
			System.out.println("입력메뉴니다"); break;
		case 2:
			System.out.println("수정메뉴입니다"); break;
		case 3:
			System.out.println("조회메뉴입니다"); break;
		case 4:
			System.out.println("삭제메뉴입니다"); break;
		case 7:
			System.out.println("프로그램이 종료됩니다"); break;
		}
		
		
	}
	public void practice9() {
		Scanner sc = new Scanner(System.in);
		System.out.print("중간고사 점수 : "); //20
		int midTerm = sc.nextInt();
		System.out.print("기말고사 점수 : "); //30
		int finalTerm = sc.nextInt();
		System.out.print("과제 점수 : "); //30
		int homework = sc.nextInt();
		System.out.print("출석 점수 : "); //20(20)
		int attd = sc.nextInt();
		
		if(attd <20.0*7) {
			System.out.printf("Fail [출석 횟수 부족 (%d/20)]\n", attd	);
		} else {
			
			
			double mid = midTerm * 0.2;
			double fin = finalTerm*0.3;
			double hw = homework * 0.3;
			double ad = midTerm;
			
			
			System.out.println("중간고가 점수(20) :" + mid);
			System.out.println("기말고사 점수(30) : " + fin );
			System.out.println("과제 점수(30) :" + hw);
			System.out.println("출석 점수(20) : " + ad);
			
			double sum = mid + fin + hw + ad;
			
			System.out.println("총점 : " + sum);
			if(sum > 70) {
				System.out.println("PASS");
			} else {
				System.out.println("Fail 점수미달");
			}
		}
		
	}
	
	public void practice8() {
		Scanner sc = new Scanner(System.in);
		System.out.print("피연산자1 입력 : ");
		int num1 = sc.nextInt();
		System.out.print("피연산자2 입력 : ");
		int num2 = sc.nextInt();
		sc.nextLine();
		System.out.print("연산자를 입력(+,-,*,/,%) : ");
		char op = sc.nextLine().charAt(0);
		
		double result = 0;
		if(num1 > 0 && num2 > 0 ) {
			switch(op) {
			case '+' : result = num1 + num2; break;
			case '-' : result = num1 - num2; break;
			case '*' : result = num1 * num2; break;
			case '/' : result = num1 / num2; break;
			case '%' : result = num1 % num2; break;
			default: System.out.println("잘못 입력하셨습니다. 프로그램을 종료합니다.");
			}
			
//			if(op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
//				System.out.println(num1 + "" + op + "" + num2 + "=" + result);
//			}
			
			switch(op) {
			case '+', '-', '*', '/', '%' :
				System.out.println(num1 + "" + op+ "" + num2 + "=" + result);
			}
		}
	}
	

}
