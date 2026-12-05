package com.kh.variable;

import java.util.Scanner;

public class D_KeyboardInput {
	public void inputScanner1() {
		Scanner sc = new Scanner(System.in);
		System.out.print("이름을 입력하세요 : ");
		String name = sc.nextLine();
		
		System.out.print("나이를 입력하세요 : ");
		int age = sc.nextInt();
		
		System.out.print("키를 입력하세요 : ");
		double height = sc.nextDouble();
		
		System.out.printf("%s님은 %d세이며 %fcm입니다.\n", name, age, height);
	}
	
	public void inputScanner2() {
		// 이름, 나이, 주소, 성별을 사용자에게 입력받아 출력하기
		Scanner sc  = new Scanner(System.in);
		
		System.out.print("이름을 입력하세요 : ");
		String name = sc.nextLine();
		
		System.out.print("나이를 입력하세요 : ");
		String strAge = sc.nextLine(); //"20"
		int age = Integer.parseInt(strAge); // 문자열로 된 데이터를 정수(int)로 바꿔줌 : 파싱 e = sc.nextInt();
		
		
		// 해결 1. 주소를 next()로 받기 
		// System.out.print("주소를 입력하세요 : ");
		// String address = sc.nextLine();
		// String address = sc.next();
		
		// 해결 2. buffer에 남아있는 줄바꿈을 nextLine()로 없애주기
		//sc.nextLine(); // 남아있는 줄바꿈 없애는 용도 
		
		// 해결 3. age를 받을 때 buffer에 남지 않도록 nextLine()을 쓴 후 파싱하기.
		System.out.print("주소를 입력하세요 : ");
		String address = sc.nextLine();
		
		// Scanner에서 nextChar() 미제공 --> 우회해서 값을 가져와야 함
		// String에서 한 글자를 뽑아서 char로 만들기 : charAt()
		// candy
		// 01234 : zero-based index
		
		System.out.print("성별을 입력하세요(M/F) : ");
		String strGender = sc.nextLine(); //"F"
		char gender = strGender.charAt(0);
		
		
		
		System.out.printf("%s(%d세,%c)님이 사시는 곳은 %s입니다.", name, age, gender, address);
	}
}
