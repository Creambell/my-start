package com.kh.operator;

public class F_Compound {
	public void method() {
		int num = 12;
		
//		num = num + 3;
//		num = num - 5;		
//		num = num * 6;		
//		num = num / 2;		
//		num = num % 4;
		
		num += 3; // num = num + 3;
		System.out.println(num);
		num -= 5; // num = num - 5;	
		System.out.println(num);
		num *= 6; // num = num * 6;	
		System.out.println(num);
		num /= 2; // num = num / 2;	
		System.out.println(num);
		num %= 4; // num = num % 4;
		System.out.println(num);
		
	}		
		

}
	
