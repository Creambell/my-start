package com.kh.practice1.func;

import java.util.Scanner;

public class VariablePractice3 {
	public void inputscanner5() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("가로 : ");
		double dNum = sc.nextDouble();
		System.out.print("세로 : ");
		double dNum2 = sc.nextDouble();
		
		
		System.out.println("면적 : " + (dNum * dNum2));
		
		System.out.println("둘레 : " + (dNum * dNum2)*2);
		
		
	}

}
