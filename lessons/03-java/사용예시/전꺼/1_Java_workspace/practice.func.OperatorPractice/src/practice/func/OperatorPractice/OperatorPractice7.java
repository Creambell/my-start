package practice.func.OperatorPractice;

import java.util.Scanner;

public class OperatorPractice7 {
	public void practice7() {
		Scanner sc =new Scanner(System.in);
		System.out.print("국어 : ");
		int kor = sc.nextInt();
		System.out.print("영어 : ");
		int eng = sc.nextInt();
		System.out.print("수학 : ");
		int mat = sc.nextInt();
		
		System.out.println();
		
		int sum = kor + eng + mat;
		double avg = sum/3.0;
		
		System.out.println("합계 :" + sum);
		System.out.println("평균 :" + avg);
		
		System.out.println(kor >= 40 && eng >= 40 && mat >= 40 && avg >= 60 ? "합격" : "불합격");
		
		
	}
}
