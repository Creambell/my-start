package practice.func.OperatorPractice;

import java.util.Scanner;

public class OperatorPractice11 {
	public void practice11() {
		Scanner sc = new Scanner(System.in);
		System.out.print("A사원의 연봉 : ");
		int a = sc.nextInt();
		System.out.print("B사원의 연봉 : ");
		int b = sc.nextInt();
		System.out.print("C사원의 연봉 : ");
		int c = sc.nextInt();
		
		double aIncen = a + a*0.4;
		double bIncen = b;
		double cIncen = c*1.15;
		//double cIncen = c + c*0.15;
		
		
		System.out.println();
		
		String str1 = "3000 이상";
		String str2 = "3000 미만";
		
		System.out.println("A사원의 연봉/연봉 + a : " + a + "/" +  aIncen);
		String aResult = aIncen >= 3000 ?  str1 : str2;
		System.out.println(aResult);
		
		System.out.println("B사원의 연봉/연봉 + a : " + b + "/" + bIncen );
		System.out.println(bIncen >= 3000 ?  str1 : str2);
		
		System.out.println("C사원의 연봉/연봉 + a : " + c + "/" + cIncen);
		System.out.println(cIncen >= 3000 ?  str1 : str2);
	}
}
