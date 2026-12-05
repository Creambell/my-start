package com.kh.practice.func;

import java.util.Scanner;

public class OperatorPractice {
	public void practice1() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("정수 하나를 입력하세요 : ");
		int num = sc.nextInt();
		
		String result = num > 0 ? "양수다" : "양수가 아니다";
		
	}
	public void practice2() {
		Scanner sc = new Scanner(System.in);
		 
		System.out.print("정수 하나를 입력하세요 : ");
		int num = sc.nextInt();
		
		String result = num > 0 ? "양수다" : ( num == 0 ? "0이다" :"양수가 아니다");
		
		System.out.println(result);
		
	}
	public void practice3() {
		Scanner sc = new Scanner(System.in);
		 
		System.out.print("정수 하나를 입력하세요 : ");
		int num = sc.nextInt();
		
		String result = num % 2 == 0 ? "짝수다" :"홀수다";
		
		System.out.println(result);
	}
	public void practice4() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("인원 수 : ");
		int num = sc.nextInt();
		System.out.print("사탕 개수 : ");
		int candy = sc.nextInt();
		
		int one = (candy / num);
		int nam = (candy % num);		
				
		System.out.printf("1인당 사탕개수 : %s" , one );
		System.out.printf("남는 사탕개수 %d : ", nam  );
						
	}
	public void practice5() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("이름 : ");	
		String name = sc.nextLine(); // 줄바꿈(\n)을 데이터로 인지

		System.out.print("학년(숫자만) : "); 
		int grade = sc.nextInt(); // 줄바꿈(\n)을 데이터로 인지하지 않음
		
		System.out.print("반(숫자만) : ");
		int clas = sc.nextInt();
		
		System.out.print("번호(숫자만) : ");

		int numb = sc.nextInt();
		
		sc.nextLine();
		System.out.print("성별(M/F) : ");
//		String gender = sc.nextLine();
		char gender = sc.nextLine().charAt(0);
		
		System.out.print("성적(소수점 아래 둘째자리까지) : ");
//		float score = sc.nextFloat();
		double score = sc.nextDouble();
		
		char result = gender =='M' ? '남': '여' ; // 이렇게 하면 M 말고 무엇을 넣든 여학생이 뜨기 때문에 조건을 추가로 붙여야 함
			
		System.out.printf("%d학년 %d반 %d번 %s %c학생의 성적은 %.2f이다." , grade, clas, numb, name, result, score);

	}
	 public void practice6() {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.print("나이 : ");
		 int num = sc.nextInt();
		 
		 String result = num < 13 ? "어린이" : (num <= 19 ? "청소년" : "성인");
		 System.out.println(result);
		 
		 
		 
	 }
	 public void practice7() {
		 Scanner sc = new Scanner(System.in);
		 
		 	System.out.print("국어 : ");
		 	int kor = sc.nextInt();
			System.out.print("영어 : ");
			int eng = sc.nextInt();
			System.out.print("수학: ");
			int math = sc.nextInt();
			
			int sum = kor + eng + math;
			double avg = sum/3;
			
			
			System.out.println("합계: " + sum);
			System.out.println("평균: " + avg);
			
			System.out.println(kor >= 40 && eng >= 40 && math >= 40 && avg >= 60 ? "합격" : "불합격");
//			String result = sum >= 40 && avg >= 60 ? "합격" : "불학격" ; //완전 틀림
//			System.out.print(result);
			
		
			
			
		 
		 
		 
	 }
	 public void practice8() {
		 Scanner sc = new Scanner(System.in);
		 System.out.print("주민번호를 입력하세요(- 포함) : ");
		 String pNo = sc.nextLine(); // 132456-2123456
		 char genderNo = pNo.charAt(7); // '2' 문자 2가 들어온거기 때문에 무엇을 쓰는 "여자" 라는 값이 나온다
		 
		 String gender = genderNo == '1' || genderNo == '3'  ? "남자" :
			 (genderNo == '2'|| genderNo ==4 ? "여자" : "알수 없는 주민번호입니다.");
		 // genderNO가 char(문자타입) 이니까 1에 ''을 붙여야 한다
		 
		 System.out.print(gender);
		 
		 
		 
		 
	 }
	 public void practice9() {
			Scanner sc = new Scanner(System.in); 
			
			System.out.print("정수1 : ");
			int num1 = sc.nextInt();
			System.out.print("정수2 : ");
			int num2 = sc.nextInt();
			System.out.print("입력 : ");
			int num = sc.nextInt();
			
			boolean result = num1 >= num || num2 < num ? true : false;
			System.out.println(result);	
		}
		public void practice10() {
			Scanner sc = new Scanner(System.in); 
			
			System.out.print("입력1 : ");
			int num1 = sc.nextInt();
			System.out.print("입력2 : ");
			int num2 = sc.nextInt();
			System.out.print("입력3 : ");
			int num3 = sc.nextInt();
			
			boolean result = num1 == num2 && num2 == num3 ? true : false;
			System.out.print(result);	
		
		}
		public void practice11() {
			Scanner sc = new Scanner(System.in); 
			
			System.out.print("A사원의 연봉 : ");
			int salaryA = sc.nextInt();
			double incentiveA = salaryA * 0.4;
			double totalSalaryA = salaryA + incentiveA;
			System.out.print("B사원의 연봉 : ");
			int salaryB = sc.nextInt();
			double incentiveB = salaryB * 0;
			double totalSalaryB = salaryB + incentiveB;
			System.out.print("C사원의 연봉 : ");
			int salaryC = sc.nextInt();
			double incentiveC = salaryC * 0.15;
			double totalSalaryC = salaryC + incentiveC;
			
			String str1 = "3000 이상";
			String str2 = "3000 미만";

			
//			String result1 = totalSalaryA >= 3000 ? "3000 이상" : "3000 미만";
//			System.out.println("A사원 연봉/연봉+a: " + salaryA + "/" + totalSalaryA + "\n" + result1);
			System.out.printf("A사원 연봉/연봉+a:  %d/%.1f\n", salaryA, totalSalaryA );  // %f 에서 %뒤에 .1 을 붙이면 소수점 1자리만 나온다
			System.out.println(totalSalaryA >= 3000 ? str1 : str2);
			
//			String result2 = totalSalaryB >= 3000 ? "3000 이상" : "3000 미만";
//			System.out.println("B사원의 연봉/연봉+a : " + salaryB + "/" + totalSalaryB + "\n" + result2 );
			System.out.println("B사원의 연봉/연봉+a : " + salaryB + "/" + totalSalaryB);
			System.out.println(totalSalaryB >= 3000 ? str1 : str2);
			
//			String result3 = totalSalaryC >= 3000 ? "3000 이상" : "3000 미만";
//			System.out.println("C사원의 연봉/연봉+a : " + salaryC + "/" + totalSalaryC + "\n" + result3); // 부동소수점 때문에 2990.0 으로 소수점이 하나밖에 안찍힘
			System.out.println("B사원의 연봉/연봉+a : " + salaryC + "/" + totalSalaryC);
			System.out.println(totalSalaryC >= 3000 ? str1 : str2);
			
//			%d : 정수형, %o : 8진수, %x : 16진수
//			%c : 문자, %s : 문자열
//			%f : 실수(소수점 아래 6자리), %e : 지수형태표현, %g : 대입 값 그대로
//			%A : 16진수 실수
//			%b : 논리형

			
		}
		
}
