package com.kr.operator;

public class D_Comparison {
	public void method() {
		int a = 10;
		int b = 25;
		
		boolean result1 = (a == b); 
		boolean result2 = (a <= b); 
		boolean result3 = (a > b);  
		
		System.out.println(result1); // false
		System.out.println(result2); // true
		System.out.println(result3); // false
		
		
		
		System.out.println("b가 양수인가? : " + (0 < b));
		System.out.println("b가 음수인가? : " + (0 > b));
		System.out.println("b가 음수인가? : " + !(0 < b));
		System.out.println("b가 홀수인가? : " + (b % 2 == 1));
		System.out.println("b가 홀수인가? : " + (b % 2 != 1));
		System.out.println("b가 짝수인가? : " + (b % 2 == 0));
		System.out.println("b가 짝수인가? : " + !(b % 2 == 1));
	}
}
