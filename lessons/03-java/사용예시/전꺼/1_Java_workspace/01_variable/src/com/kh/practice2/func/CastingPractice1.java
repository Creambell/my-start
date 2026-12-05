package com.kh.practice2.func;

import java.util.Scanner;

public class CastingPractice1 {
	public void inputScanner1() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("문자 : ");
		String str = sc.nextLine();
		char ch = str.charAt(0);
		
				
		
//		int unicode = (int)ch;
//		System.out.print(ch + " unicode : " + unicode ); 이렇게 써도 됨
		
		System.out.print(ch + " unicode : " + (int)ch );
		
		
		
		
	}

}
