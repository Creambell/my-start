package practice.func.OperatorPractice;

import java.util.Scanner;

public class OperatorPractice3 {
	public void practice3 () {
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 하나 입력 : ");
		int num = sc.nextInt();
		
		String st = num%2 == 0 ? "짝수다" : "홀수다";
		System.out.println(st);
	}
}
