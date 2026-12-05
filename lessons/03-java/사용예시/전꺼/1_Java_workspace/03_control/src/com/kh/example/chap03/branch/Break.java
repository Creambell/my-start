package com.kh.example.chap03.branch;

import java.util.Scanner;

public class Break {

	public void method() {
		// 문자열을 입력 받아 글자 개수를 출력하는 반복 프로그램 -> String.length():int
		// end가 들어오면 반복 종료
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("문자열 입력 : ");
			String st =sc.nextLine();
			
			if(st.equals("end")) {
				break;
			}
			
			int length = st.length();
			System.out.println(st + "의 길이 : " + length);
		}
	}
}
