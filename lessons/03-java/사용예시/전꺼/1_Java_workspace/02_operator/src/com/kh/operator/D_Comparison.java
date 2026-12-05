package com.kh.operator;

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
		
		System.out.println("b가 양수인가? :" + (0<b));
		System.out.println("b거 음수인가? : " + (0>b));
//		System.out.println("b거 음수인가? : " + !(0<b)); (!을 붙이면 부등호가 반대가 되기 때문에 >=이 되기 떄문에 같지 않다
		
		System.out.println("b가 홀수인가? : " + (0<b%2));
		System.out.println("b가 홀수인가? : " + !(0==b%2)); //이게 더 깔끔함
		System.out.println("b가 짝수인가? : " + (0==b%2));
		
		
	}

}
