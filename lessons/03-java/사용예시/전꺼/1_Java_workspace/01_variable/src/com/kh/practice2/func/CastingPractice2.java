package com.kh.practice2.func;

import java.util.Scanner;

public class CastingPractice2 {
	public void inputScanner2() {
		Scanner sc = new Scanner(System.in);
		
		/*System.out.print("국어 : ");
		double subject = sc.nextDouble();
		System.out.print("영어 : ");
		double subject1 = sc.nextDouble();
		System.out.print("국어 : ");
		double subject2 = sc.nextDouble();
		
		System.out.println("총점 : " + (int)(subject + subject1 + subject2));
		System.out.println("평균 : " + (int)(subject + subject1 + subject2)/3); 이렇게 해도 됨
		*/ 
		System.out.print("국어 : ");
		double kor = sc.nextDouble();
		System.out.print("영어 : ");
		double eng = sc.nextDouble();
		System.out.print("국어 : ");
		double mat = sc.nextDouble();
		
		int sum = (int)(kor + eng + mat);
		int avg = sum/3;
		
		System.out.println("총점 : " + sum);
		System.out.println("평균 : " + avg);
		
		
		
	}

}
