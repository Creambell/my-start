package com.kh.practice.array;

import java.util.Scanner;

public class ArrayPractice {

	public void practice1() {
		int[] arr = new int[10];
		for(int i = 0; i < arr.length; i++) {
			arr[i] = i+1;
		System.out.println(arr[i] + " ");
		}
	}
	
	public void practice2() {
		int[] arr = new int[10];
		for(int i = 0; i < arr.length; i++) {
			arr[i] = 10-i;
		System.out.println(arr[i] + " ");
		}
	}
	public void practice3() {
		Scanner sc = new Scanner(System.in);
		System.out.println("양의 정수 하나를 입력하시오 : ");
		int num = sc.nextInt();
		
		int[] arr = new int[num];
		for(int i = 0; i < arr.length; i++) {
			arr[i] = i+1;
		System.out.print(arr[i] + " ");
		}
	}
	public void practice4() {
		String[] arr = new String[5];
		arr[0] = "사과";
		arr[1] = "귤";
		arr[2] = "포도";
		arr[3] = "복숭아";
		arr[4] = "참외";
		
		System.out.print(arr[1]);
	}
	public void practice5() {
		Scanner sc = new Scanner(System.in);
		System.out.println("문자열을 입력하시오 : ");
		String st = sc.nextLine();
		System.out.println("문자를 입력하시오 : ");
		char ch = sc.nextLine().charAt(0);
		
		char chArr[] = new char[10];
		
		
		
	}
	public void practice6() {
		String[] stArr = {};
		Scanner sc = new Scanner(System.in);
		System.out.println("0 ~ 6 사이 숫자 입력 : ");
		int num = sc.nextInt();
		
		
	}
}
