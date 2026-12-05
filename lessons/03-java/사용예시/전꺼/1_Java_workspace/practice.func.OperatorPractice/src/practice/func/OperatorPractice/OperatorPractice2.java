package practice.func.OperatorPractice;

import java.util.Scanner;

public class OperatorPractice2 {
	public void practice2() {
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 하나 입력 : ");
		int num = sc.nextInt();
		
		String st = num > 0 ? "양수다" : (num == 0 ? "0이다" :"양수가 아니다" );
		System.out.print(st);
	}
}
