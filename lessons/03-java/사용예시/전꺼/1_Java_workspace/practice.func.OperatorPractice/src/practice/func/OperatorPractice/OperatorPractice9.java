package practice.func.OperatorPractice;

import java.util.Scanner;

public class OperatorPractice9 {

	public void method9() {
		Scanner sc = new Scanner(System.in);
		System.out.println("중간고사 점수 : ");
		int mid = sc.nextInt();
		System.out.println("기말고사 점수 : ");
		int fin = sc.nextInt();
		System.out.println("과제 점수 : ");
		int home = sc.nextInt();
		System.out.println("출석 횟수 : ");
		int attd = sc.nextInt();
		
		if(attd < 20*0.7) {
			System.out.printf("Fail [출석 회수 부족 (%d/20)]\n" , attd);
		} else {
			double mi = mid*0.2;
			double fi = fin*0.3;
			double ho = home*0.3;
			double at = attd;
			
			System.out.println("중간고사 점수 : " + mi);
			System.out.println("기말고사 점수 : " + fi);
			System.out.println("과제 점수 : " + ho);
			System.out.println("출석 횟수 : " + at);
			
			double sum = mi + fi + ho + at;
			System.out.println("총점 : " + sum);
			if(sum >= 70) {
				System.out.println("PASS");
			} else {
				System.out.println("Fail [점수 미달]");
			}
		}
	}

}
