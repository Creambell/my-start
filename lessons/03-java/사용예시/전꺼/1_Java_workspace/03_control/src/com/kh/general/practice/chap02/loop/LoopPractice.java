package com.kh.general.practice.chap02.loop;

import java.util.Scanner;

public class LoopPractice {
	public void practice1() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("1이상의 숫자를 입력하세요 : ");
		int num = sc.nextInt();
		
		if (num < 1) {
			System.out.print("1 이상의 숫자를 입력해주세요. ");
		} else {
			for(int i = 1; i <= num; i++) {
				System.out.print(i + " ");
			}
			
		}
			
	}
	
	public void practice2() {
		
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.print("1이상의 숫자를 입력하세요 : ");
			int num = sc.nextInt();
			
			if (num < 1) {
				System.out.println("1 이상의 숫자를 입력해주세요. ");
			} else { 
				for(int i = 1; i <= num; i++) {
					System.out.print(i + " ");
			
				} System.out.println(); break;
			
			}
		}	
	}
	
	public void practice3() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("1이상의 숫자를 입력하세요 : ");
		int num = sc.nextInt();
		
		if (num < 1) {
			System.out.print("1 이상의 숫자를 입력해주세요. ");
		} else {
			for(int i = num; i >= 1; i--) {
				System.out.print(i + " ");
			}
			
		}
		
	}
	
	public void practice4() {
		
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.print("1이상의 숫자를 입력하세요 : ");
			int num = sc.nextInt();
			
			if (num < 1) {
				System.out.println("1 이상의 숫자를 입력해주세요. ");
			} else {
				for(int i = num; i >= 1; i--) {
					System.out.print(i + " ");
					
				}
			System.out.println(); break;
			}	
		}
		
	}
	
	public void practice5() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("정수를 하나 입력하세요 : ");
		int num = sc.nextInt();
		
		int sum = 0;
		for(int i = 1; i <= num; i++) {		
			sum += i;
			
			if(i==1) {
				System.out.print(i); 
			} else {
				System.out.print("+" + i);
			}
		} 
		System.out.print("=" + sum);
	}
	
	public void practice6() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("첫 번째 숫자 : ");
		int start = sc.nextInt();
		System.out.print("두 번째 숫자 : ");
		int end = sc.nextInt();
		
		int min = 0;
		int max = 0;
		
			if(start > end) {
				max = start;
				min = end;
			} else {
			min = start;
			max = end;
		}
			for (int i = min; i <= max; i++) {
				
				if(start >= 1 && end >= 1) {
					System.out.print(i + " ");
				} else {
					System.out.print("1 이상의 숫자를 입력해주세요.");
				}
				
			}
			
	}
	
	public void practice7() {
		Scanner sc = new Scanner(System.in);
		
		while(true) {
		System.out.print("첫 번째 숫자 : ");
		int start = sc.nextInt();
		System.out.print("두 번째 숫자 : ");
		int end = sc.nextInt();
		
		int min = 0;
		int max = 0;
		
			if(start > end) {
				max = start;
				min = end;
			} else {
			min = start;
			max = end;
		}
			 {
				
				if(start >= 1 && end >= 1) {
						for (int i = min; i <= max; i++) {
							System.out.print(i + " ");
						}System.out.println(); break;
					} else { 
					System.out.print("1 이상의 숫자를 입력해주세요.");	
					System.out.println();
				} 
				
			}
		}	
	}
	
	public void practice8() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("숫자 :");
		int dan = sc.nextInt();
		
		if(dan >= 1 && dan <=9) {
			System.out.println("===== " + dan + "단" + " =====");
			
			for(int i =1; i <=9; i++) {
				System.out.println(dan + "*" + i + "=" + (dan*i));
			}
		} else {
			System.out.println("9 이하의 숫자만 입력해 주세요.");
		}
		
		
		
	}
	
	public void practice9() {
		
		 Scanner scanner = new Scanner(System.in);
	        System.out.print("숫자를 입력하세요: ");
	        int num = scanner.nextInt();

	        if (num <= 9 && num > 0) {
	            for (int i = num; i <= 9; i++) {
	                System.out.println("===== " + i + "단 =====");
	                for (int j = 1; j <= 9; j++) {
	                    System.out.println(i + " * " + j + " = " + (num * j));
	                }
	                System.out.println();
	            }
	        } else {
	            System.out.println("9 이하의 숫자만 입력해주세요.");
	        }
	        
	    }
		    

	
	public void practice10() {
		
		Scanner scanner = new Scanner(System.in);
		while(true) {
				System.out.print("숫자를 입력하세요: ");
			    int num = scanner.nextInt();
			
			    if (num <= 9 && num > 0) {
			        for (int i = num; i <= 9; i++) {
			            System.out.println("===== " + i + "단 =====");
			            for (int j = 1; j <= 9; j++) {
			                System.out.println(i + " * " + j + " = " + (num * j));
			            }
			            
			        } System.out.println(); break;
			    } else {
			        System.out.println("9 이하의 숫자만 입력해주세요.");
		    }
		}
	}
	
	public void practice11() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("시작 숫자 : ");
		int start = sc.nextInt();
		System.out.print("공차 : ");
		int num = sc.nextInt();
		
		
		for(int i = 1; i <= 10; i++) {
			System.out.print(start + " ");
			start += num;
		}
		
	}
	
	public void practice12() {
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.print("연산자를(+, -, *, /, %) : ");
			String op = sc.next();
			if(op.equals("exit")) {
				System.out.println("프로그램을 종료합니다. ");
			}
			
			System.out.print("정수 1 : ");
			int num1 = sc.nextInt();
			System.out.print("정수 2 : ");
			int num2 = sc.nextInt();
			
			switch(op) {
			case "+": 
				System.out.printf("%d %s %d = %d\n",num1, op, num2, (num1 + num2));
				break; 
			case "-": 
				System.out.printf("%d %s %d = %d\n",num1, op, num2, (num1 - num2));
				break;
			case "*": 
				System.out.printf("%d %s %d = %d\n",num1, op, num2, (num1 * num2));
				break;
			case "/": 
				if(num2 == 0) {
					System.out.println("0으로 나눌 수 없습니다. 다시 입력해주세요");
				} else {
					System.out.printf("%d %s %d = %d\n",num1, op, num2, (num1 / num2)); 
					}break;
			case "%":
				if(num2 == 0) {
					System.out.println("0으로 나눌 수 없습니다. 다시 입력해주세요");
				} else {
					System.out.printf("%d %s %d = %d\n",num1, op, num2, (num1 % num2)); 
					}break;
			
			default: System.out.println("없는 연산자입니다. 다시 엽력해주세요.");
			}
		}
			
	}
	
	public void practice13() {
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 입력 : ");
		int num = sc.nextInt();
		
		for(int i = 1; i <= num; i++) {
			for(int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public void practice14() {
		Scanner sc = new Scanner(System.in);
		System.out.print("정수 입력 : ");
		int num = sc.nextInt();
		
		for(int i = 1; i <= num; i++) {
			for(int j = num; j >= i; j--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
