package com.kr.operator;

import java.util.Scanner;

public class G_Triple {
	public void method1() {
		// 입력한 정수가 홀수인지 짝수인지 판별
		// 홀수면 "홀수입니다" 출력
		// 짝수면 "짝수입니다" 출력
		
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 하나 입력 : " );
		int num = sc.nextInt();
		
		String result = num%2 == 0 ? "짝수입니다" : "홀수입니다";
		System.out.println(result);
	}
	
	public void method2() {
		// 입력한 정수가 양수인지 아닌지 판별
		// 양수(>0)면 "양수다", 양수가 아니면 "양수가 아니다"문장 출력
		
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 하나 입력 : ");
		int num = sc.nextInt();
		
		//String result = num > 0 ? "양수다" : "양수가 아니다";
		
		// +) 0일 떄는 "0이다" 문장 출력
		String result = num > 0 ? "양수다" : (num == 0 ? "0이다" : "양수가 아니다" );
		System.out.println(result);
	}
}
