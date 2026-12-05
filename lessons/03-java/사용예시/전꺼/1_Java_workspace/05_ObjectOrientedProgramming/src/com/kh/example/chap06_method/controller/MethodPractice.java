package com.kh.example.chap06_method.controller;

import java.util.Arrays;

import com.kh.example.chap05_constructor.model.vo.User;

public class MethodPractice {
	// 1. 매개변수 없고 반환 값 없는 메소드
	public void method1() {
		// 반환 값X    매개변수X
		System.out.println("매개변수와 반환 값 둘 다 없는 메소드입니다.");
	}
	// 2. 매개변수 없고 반환 값 있는 메소드
	public int method2() {
		//return 0;
		
		int num = 10;
		return num;
	}
	// 3. 매개변수 있고 반환 값 없는 메소드
	public void method3(String name) {
		System.out.println(name + "님 환영합니다");
	}
	// 4. 매개변수 있고 반환 값 있는 메소드
	public char method4(String str, int index) {
		char ch = str.charAt(index);
		return ch;
	}
	
	// 매개변수/반환 값이 배열일 때 주소 값이 넘어가는 것 확인
	public int method5(double[] dArr) { //doubleArray가 dArr로 주소값 들어가면서 얕은복사
		System.out.println("MethodPractice dArr : " + dArr); 
		
		dArr[0] = 99.9;
		System.out.println("MethodPractice dArr : " + Arrays.toString(dArr));
		
		int sum = 0;
		for(int i = 0; i < dArr.length; i++) {
			sum += dArr[i];
		}
		
		return sum;
	}
	
	public User method6(String[] strArr) { // 어딨는지 모르는 User이기 때문에 import 하기
		System.out.println("MethodPractice strArr : " + strArr);
		
		User u = new User(strArr[0], strArr[1]);
		u.inform();
		System.out.println("MethodPractice u : " + u);
		return u;
	}
	
	
	
	
	
	
	
	
	
}
