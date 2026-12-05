package com.kh.operator;

import java.util.Scanner;

public class E_Logical {
	public void method() {
		// 입력한 정수 값이 1~100 사이의 숫자인지 확인 (입력 해야하니까 scanner 가 필요함)
		// = 숫자가 1이상이고 100이하이다
		// = 숫자(num)가 1이상 그리고 100이하 이다
		// :            &&
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 : ");
		int num = sc.nextInt();
		
		System.out.println("1부터 100사이인지 확인 : " + (1<=num && 100>=num));

		
	}
	
	public void method1() {
		// 입력한 문자 값이 대문자인지 확인
		Scanner sc = new Scanner(System.in);
		
		System.out.print("문자 하나 입력 : ");
		String str = sc.nextLine();
		char ch = str.charAt(0);
		
//		int unicode = ch;
//		System.out.println("영어가 대문자입니까? : " + (unicode>=65 && unicode<=90));
		System.out.println("영어가 대문자입니까? : " + (ch >= 'A' && ch <= 'Z'));//문자는 숫자로 관리 되어있기 때문에 이렇게 써도 됨(문자열은 안됨))
		
		//입력한 값이 Y,y 인지 확인
		System.out.print("계속하시겠습니까? 계속하시려면 Y 또는 y를 입력하세요 : ");
//		String str2 = sc.nextLine();  
//		char ch2 = str2.charAt(0);    이 두줄을 아래처럼 한줄로 바꿔 쓸 수 있다
		char ch2 = sc.nextLine().charAt(0);  // 메소드 체이닝 (대신 오류를 찾기 힘들다)
		System.out.println("계속 하겠다고 했습니까? : " + (ch2=='Y' || ch2=='y'));
	}

}
