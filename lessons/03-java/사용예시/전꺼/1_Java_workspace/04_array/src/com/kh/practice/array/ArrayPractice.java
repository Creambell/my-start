package com.kh.practice.array;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPractice {
	 public void practice1() {
		 int[] arr = new int[10];
		 
		 for(int i = 0; i < 10; i++) {
			 arr[i] = i + 1;
			 System.out.print(arr[i] + " ");
		 }
	 }
	 
	 public void practice2() {
		 int[] arr = new int[10];
		 
		 for(int i = 0; i < 10; i++) {
			 arr[i] = arr.length - i;
			 System.out.print(arr[i] + " ");
		 }
	 }
	 
	 public void practice3() {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.print("양의 정수 : ");
		 int num = sc.nextInt();
		 
		 int[] arr = new int[num];
		 
		 for(int i = 0; i < num; i++) {
			 arr[i] = i + 1;
			 System.out.print(arr[i] + " ");
		 }
	 }
	 
	 public void practice4() {
		 String[] arr = {"사과", "귤", "포도", "복숭아", "참외"};
		 
		 System.out.print(arr[1]);
		 
		 
	 }
	 
	 public void practice5() {
		 
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.print("문자열 : ");
		 String str = sc.nextLine();
		 System.out.print("문자 : ");
		 char ch = sc.nextLine().charAt(0);
		 
		 char[] chArr = new char[str.length()];
		 int count = 0;
		 
		 System.out.print(str + "에" + ch + "가 존재하는 위치(인덱스) : ");
		 for(int i = 0; i < str.length(); i++ ) {
			 chArr[i] = str.charAt(i);
			 
			 if(ch == chArr[i]) {
				 count++;
				 System.out.print(i + " ");
				 
			 }
		 }
		 
		 System.out.println();
		 System.out.println(ch + " 개수 :" + count);	 
	 }
	 
	 public void practice6() {
		 String[] arr = {"월", "화", "수", "목", "금", "토", "일"};
		 
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.print("0 ~ 6 사이 숫자 입력 : ");
		 int num = sc.nextInt();
		 
		 if(num >= 0 && num <=6) {
			 System.out.print(arr[num] + "요일");
		 } else {
			 System.out.print("잘못 입력하였습니다.");
		 }
		 
	 }

	 public void practice7() {
		 
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.print("정수 : ");
		 int num = sc.nextInt();
		 int[] arr = new int[num];
		 
		 int sum = 0;
		 for(int i = 0; i < num; i++) {
			 System.out.print("배열" + i + " 번째 인덱스에 넣을 값 : " );
			 arr[i] = sc.nextInt();
		 }
		 
		 for(int i = 0; i < arr.length; i++) {
			 sum += arr[i];
			 System.out.print(arr[i] + " ");
		 }
		 System.out.println();
		 System.out.println("총합 :" + sum);
	 }
	 
	 public void practice8() {
		 Scanner sc = new Scanner(System.in);
		 
		 String[] arr = {"후라이드", "양념"};
		 
		 System.out.print("치킨 이름을 입력하세요 : ");
		 String chicken = sc.nextLine();
		 
		 boolean check = false;
		 for(int i = 0 ; i < arr.length ; i++) {
			 if(arr[i].equals(chicken)) {
				 check = true;
				 break;
			 }
		 }
		 
		 if(check) {
			 System.out.println(chicken + "치킨 배달 가능");
		 } else {
			 System.out.println(chicken + "치킨은 없는 메뉴입니다.");
		 }
		 
	 }
	 
	 public void practice9() {
		 Scanner sc = new Scanner (System.in);
		 
		 System.out.print("주민등록번호(-포함) : ");
		 String id = sc.nextLine();
		 
		 char[] chArr = new char[id.length()];
		 for(int i = 0; i < id.length(); i++) {
			 chArr[i] = id.charAt(i);
		 }
		 
		 char[]	copyArr = new char[chArr.length];
		 System.arraycopy(chArr, 0, copyArr, 0, 8);
		 for(int i = 8; i < copyArr.length; i++ ) {
			 copyArr[i] = '*';
		 }
		 
		 for(int i = 0; i < copyArr.length; i++) {
			 System.out.print(copyArr[i]);
		 }
		 
		 for(int i = 0 ; i < copyArr.length; i++) {
			 if(i >= 8) {
				 copyArr[i] = '*';
			 } else {
				 copyArr[i] = chArr[i];
			 }
			 
//			 System.out.print(copyArr[i]);
		 }
	 }
	 
	 public void practice10() {
		 int[] arr = new int[10];
		 for(int i =0; i < arr.length; i++) {
			 arr[i] = (int)(Math.random()*10 + 1); // 03_cotrol chap02loop b_while method5()참조
			 System.out.print(arr[i] + " ");
		 }
	 }
	 
	 public void practice11() {
		 Scanner sc = new Scanner(System.in);
			System.out.print("배열의 크기를 입력하세요 : ");
			String[] strArr = new String[sc.nextInt()];
			
			sc.nextLine();
			
			for(int i = 0; i < strArr.length; i++) {
				System.out.print(i+1 + "번째 문자열 : ");
				strArr[i] = sc.nextLine();
			}
			
			String user = null;
			do {
				System.out.print("더 값을 입력하시겠습니까?(Y/N) : ");
				user = sc.nextLine();
				
				if(user.toUpperCase().equals("Y")) {
					System.out.print("더 입력하고 싶은 개수 : ");
					int add = sc.nextInt();
					String[] newArr = new String[strArr.length + add];
					System.arraycopy(strArr, 0, newArr, 0, strArr.length);
					
					sc.nextLine();
					
					for(int i = strArr.length; i < newArr.length; i++) {
						System.out.print(i+1 + "번째 문자열 : ");
						newArr[i] = sc.nextLine();
					}
					
					strArr = newArr;
				}
				
			} while(!user.toUpperCase().equals("N"));
			
			System.out.println(Arrays.toString(strArr));
	 }

}
		 
			
		 

	 
	 
	

