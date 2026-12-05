package com.kh.example.chap02.loop;

import java.util.Scanner;

public class A_For {
	public void method1() {
		// 1부터 5까지 출력
		for(int i = 1; i <=5; i++) {
			System.out.println(i);
		}
	}
	public void method1_1() {
		// 자기소개 다섯번 하기 : 내 이름은 최민준이야
		for(int i = 1; i <=5; i++) {
			System.out.println("내 이름은 최민준이야");
		}
	}
	public void method2() {
		// 5부터 1까지 출력
		for(int i = 5; i >= 1; i--) {
			System.out.println(i);
		}
		System.out.println();
		
		for(int i = 1; i <=5; i++) {
			System.out.println(6-i);
		}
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
		for(int i = 1; i <=10; i+=2) {
			System.out.println(i);
		}
		
		for(int i = 1; i <=10; i++) {
			if(i%2 !=0) {
			System.out.println(i);
			}
		}
	}
	public void method4() {
		// 정수 두 개를 입력받아 그 사이 숫자 출력
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 두 개를 입력하세요");
		System.out.println("단, 첫 번째 숫자를 두 번째 숫자보다 작게 입력하세요");
		System.out.print("첫 번째 숫자 : ");
		int start = sc.nextInt();
		System.out.print("두 번째 숫자 : ");
		int end = sc.nextInt();
		
//		for(int i = start; i<=end; i++) {
//			System.out.println(i);
//		}
		// 사용자가 실수로 첫 번째 숫자를 두 번째 숫자보다 크게 입력했을 때는
		// 위 for문이 아예 돌지 않음 : 처음부터 조건식이 false가 나오기 때문
		// 이를 해결하기 위해 임시 변수 두 개 더 추가 : min, max
		
		int min; // 두 정수 중 작은 값
		int max; // 두 정수 중 큰 값
		
		if(start > end) {
			min = end;
			max = start;
		} else { // start <= end
			min = start;
			max = end;
		}
		for(int i = min; i <=max; i++) {
			System.out.println(i);
		}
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
	public void method5() {
		// 1부터 10 사이의 임의의 난수를 정해 1부터 난수까지의 합계 출력
//		double random = Math.random();
//		System.out.println(random);
		/*
		(0단계) 0 <= Math.random() <  1               : 0~0.99999999999....
		(1단계) 0 <= Math.random()*10 < 10            : 0~9.99999999999....
		(2단계) 1 <= Math.random()*10 + 1 < 11        : 1~10.99999999999....
		(3단계) 1 <= (int)(Math.random()*10 + 1) < 11 : 1~10
		 */
		
		int random = (int)(Math.random()*10 + 1);
		System.out.println(random);
		
		int sum = 0;
		for(int i = 1; i <=random; i++) {
			// sum = sum + 1
			sum += i;
		}
			System.out.println("1부터" + random + "까지 정수 합계 : " + sum);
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
		for(int i = 2; i <= 9; i++) {
			for(int j = 1; j <= 9; j++) {
				System.out.printf("%d*%d = %d\n", i, j,i*j);
			}
		} 
	}
	public void method7() {
		// 아날로그 시계 : 0시 0분 ~ 23시 59분
		for(int i = 0; i <= 23; i++) {
			for(int j = 0; j <= 59; j++) {
				System.out.println("아날로그 시계 : "+ i +"시"+ j + "분");
			}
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
		for(int r = 1; r<=row; r++) {
			for(int c = 1; c<=5; c++) {
				System.out.print("*");
			}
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
		
		for(int r = 1; r<=row; r++) {
			for(int c = 1; c<=col; c++) {
				if(r==c) {
					System.out.print(r);
				} else {
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}
}
