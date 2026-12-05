package practice.func.OperatorPractice;

import java.util.Scanner;

public class practice {
	public void practice8() { 
		Scanner sc = new Scanner(System.in);
		System.out.println("숫자 하나를 입력하시오 : ");
		int num = sc.nextInt();
		
		for(int i = num; i > 0; i--) {
			for(int j = i; j > 0 ; j--) {
			System.out.print("*");
			}
			System.out.println();
		}
		for(int i = num; i > 0; i--) {
			for(int j = num; j > num-i; j--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
}
