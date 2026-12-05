package com.kh.example.chap02.loop;

import java.util.Scanner;

public class B_While {
	public void method1() {
		// 1부터 5까지 출력
		int i = 1;
		while(i <= 5) {
			System.out.println(i);
			i++;
			}
		return;
		}
	
	public void method1_1() {
		// 자기소개 다섯번 하기 : 내 이름은 최민준이야
		int i = 0;
		while(i < 5) {
			System.out.println("내 이름은 최민준이야");
			i++;
		}
	}
	public void method2() {
		// 5부터 1까지 출력
		int i = 5; 
		do {
			System.out.println(i);
			i--;
		} while(i > 0);
	}
		
	public void method2_1() {
		// 8부터 3까지 출력
		for(int i = 8; i >= 3; i--) {
			System.out.println(i);
		}
		System.out.println();
		for(int i = 0; i <=6; i++) {
			System.out.println(8-i);
		}
	}
	public void method3() {
		// 1에서 10 사이의 홀수만 출력
		int i = 1;
		do {
			System.out.println(i);
			i+=2;
		} while(i <= 10);
	}
	public void method4_1() {
		// 정수 하나를 입력받아 그 수가 1~9사이의 숫자일 때만 그 수의 구구단
		// 조건이 맞지 않으면 "1~9사이의 양수를 입력하셔야 합니다" 출력
		Scanner sc = new Scanner(System.in);
		System.out.print("1~9 사이의 양수를 입력하세요 : ");
		int dan = sc.nextInt();
		
		if(dan >= 1 && dan <= 9) {
			// 구구단 출력
			for(int i = 1; i <=9; i++) {
				System.out.println(dan +"*" +  i + "=" + (dan*i));
			}
		} else {
			System.out.println("1~9사이의 양수를 입력하셔야 합니다");
		}
	}	
	
	public void method5_1() {
		// 1부터 50까지 중 임의의 난수를 뽑아 홀수인지 짝수인지 판별하기
		
		int random =(int)(Math.random()*50+1);
		System.out.println(random);
		if(random%2 == 0 ) {
			System.out.println("짝수");
		} else {
			System.out.println("홀수");
		}
	}
	public void method6() {
		// 2단부터 9단까지 출력
		int i = 2;
		while(i <= 9) {
			int j = 1;
			while(j <= 9) {
				System.out.printf("%d*%d = %d\n", i, j,i*j);
				j++;
			}
			i++;
		}
	}
		
	public void method7() {
		// 아날로그 시계 : 0시 0분 ~ 23시 59분
		int i = 0;
		while(i < 24) {
			int j = 0;
			while(j < 60) {
				System.out.println("아날로그 시계 : "+ i +"시"+ j + "분");
				j++;
			}
			i++;
		}
	}
		
	public void method8() {
		// 한 줄에 별 표(*)가 5번 출력되는데 그 줄은 사용자가 입력한 수만큼 출력
		/*
			출력할 줄 수 : 3
		 	*****
		 	*****
		 	*****
		 */
		Scanner sc = new Scanner(System.in);
		System.out.print("출력할 줄 수 : ");
		int row = sc.nextInt();
		
		int r = 1;
		while(r<=row) {
			int c = 1;
			while(c<=5) {
				System.out.print("*");
				c++;
			}
			r++;
			System.out.println();
		}
	}
	
	public void method9() {
		// 한 줄에 별 표 문자를 입력한 줄 수와 칸 수 만큼 출력
		// 단, 줄 수와 칸 수가 일치하는 위치에는 줄 번호에 대한 정수 출력 
		Scanner sc = new Scanner(System.in);
		System.out.print("줄 수 : ");
		int row = sc.nextInt();
		System.out.print("칸 수 : ");
		int col = sc.nextInt();
		
		int r = 1;
		do {
			int c = 1;
			do {
				if(r==c) {
					System.out.print(r);
				} else {
					System.out.print("*");
				}
				c++;
			} while(c <= col);
			System.out.println();
			r++;
		} while(r<=row);
	}
	public void method10() {
		Scanner sc = new Scanner(System.in);
		
		int menuNum = 0;
		while(menuNum !=9) {
			System.out.println("1. 1~5까지 출력");
			System.out.println("2. 5~1까지 출력");
			System.out.println("3. 1~10까지 홀수 출력");
			System.out.println("9. 종료");
			System.out.print("메뉴 번호 : ");
			menuNum = sc.nextInt();
			
			switch(menuNum) {
			case 1: method1(); break;
			case 2: method2(); break;
			case 3: method3(); break;
			case 9: System.out.println("종료합니다"); break;
			default: System.out.println("잘못 입력하였습니다");
			}
		}
	}
	public void method11() {
		Scanner sc = new Scanner(System.in);
		
		int menuNum = 0;
		while(true) {
			System.out.println("1. 1~5까지 출력");
			System.out.println("2. 5~1까지 출력");
			System.out.println("3. 1~10까지 홀수 출력");
			System.out.println("9. 종료");
			System.out.print("메뉴 번호 : ");
			menuNum = sc.nextInt();
			
			switch(menuNum) {
			case 1: method1(); break;
			case 2: method2(); break;
			case 3: method3(); break;
			case 9: System.out.println("종료합니다"); return;
			default: System.out.println("잘못 입력하였습니다");
			}
		}
	}
	public void method12() {
		// 키보드로 문자열을 입력 받아 해당 문자열 출력을 반복 실행  
		// exit가 들어오면 exit까지 출력하고 반복 종료 
		
		
		Scanner sc = new Scanner(System.in);
		String st = "";
		
		while(!st.equals("exit")) {
			System.out.print("문자열 입력 : ");
			st = sc.nextLine();
			System.out.println("st : " + st);
		
		}
	}
	
	public void method12_1() {
		
		Scanner sc = new Scanner(System.in);
		String st = null;
		do {
			System.out.print("문자열 입력 : ");
			st = sc.nextLine();
			System.out.println("st : " + st);
		} while(!st.equals("exit"));
		
	}
	
	
}
		