package com.kh.general.practice.chap02.loop;

import java.util.Scanner;

public class LoopPractice {

	public void practice1() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("1이상의 숫자를 입력하세요 : ");
		int i = sc.nextInt();
		
		if(i>=1) {
			for(int a = 1; i >= a; a++) {
				System.out.println(a);
			}
		} else {
			System.out.println("1이상의 숫자를 입력하세요 : ");
		}
	}
	
	public void practice2() {
		Scanner sc = new Scanner(System.in);
		System.out.println("1이상의 숫자를 입력하세요 : ");
		int i = sc.nextInt();
		
		if(i<1) {
			for(int a = 1; i<a; a--) 
			System.out.println("1이상의 숫자를 입력하세요 : ");
		} else {
			for(int a = 1; i >= a; a++) {
				System.out.println(a);
		}
	}
}
	
	
	public void practice3() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("1이상의 숫자를 입력하세요 : ");
		int i = sc.nextInt();
		
		if(i>=1) {
			for(int a = i; a >=1; a--) {
				System.out.println(a);
			}
		} else {
			System.out.println("1이상의 숫자를 입력하세요 : ");
		}
	}
	public void practice4() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("1이상의 숫자를 입력하세요 : ");
		int i = sc.nextInt();
	}
		
	public void practice5() {
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 하나를 입력하세요 : ");
		int i = sc.nextInt();
		
		int sum = 0;
		for(int a = 1; a <=i; a++) {
			sum += a;
		}
			System.out.println(sum);
	}
	
	public void practice6() {
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 두 개를 입력하시오.");
		System.out.print("첫 번째 숫자 : ");
		int s = sc.nextInt();
		System.out.print("두 번째 숫자 : ");
		int e = sc.nextInt();
		
		if(s<e) {
			for(int i = s; i <= e; i++) {
				System.out.println(i);
			} {
			System.out.println();
			} 
		}
	}
	
	public void practice7() {
		
	}
	public void practice8() {
		Scanner sc = new Scanner(System.in);
		System.out.print("숫자를 입력하세요 : ");
		int dan = sc.nextInt();
		
		for(int i = 1; i <=9; i++) {
			System.out.println(dan +"*" +  i + "=" + (dan*i));
		}
	}
	public void practice9() {
		Scanner sc = new Scanner(System.in);
		System.out.println("숫자를 입력하세요");
		int a = sc.nextInt();
		
		for(int i = a; i <= 9; i++) {
			for(int j = 1; j <= 9; j++) {
				System.out.printf("%d*%d = %d\n", i, j, i*j);
			} 
		}
	}
	public void practice10() {
		Scanner sc = new Scanner(System.in);
		System.out.println("숫자를 입력하세요");
		int a = sc.nextInt();
		
		for(int i = a; i <= 9; i++) {
			for(int j = 1; j <= 9; j++) {
				System.out.printf("%d*%d = %d\n", i, j, i*j);
			} 
		}
	}	
}
