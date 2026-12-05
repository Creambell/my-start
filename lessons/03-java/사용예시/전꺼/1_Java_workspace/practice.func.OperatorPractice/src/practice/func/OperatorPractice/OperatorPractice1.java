package practice.func.OperatorPractice;

import java.util.Scanner;

public class OperatorPractice1 {
	public void practice1 () {
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 하나 입력 : " );
		int num = sc.nextInt();
		
		String st = 0 < num ? "양수다" : "양수가 아니다";
		System.out.println(st);
		
	}
}
