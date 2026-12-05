package com.kh.example.chap01_throws.run;

import com.kh.example.chap01_throws.controller.ThrowsController;

public class Run {
//	public static void main(String[] args) throws Exception {
	public static void main(String[] args) {
		ThrowsController tc = new ThrowsController();
		System.out.println(12/0);
		
		try {
			tc.method1();
		} catch (Exception e) {
			e.printStackTrace(); // 에러가 뭔지 알려줌
//			System.out.println("예외를 잡았습니다.");
		}
		
		System.out.println("정상적으로 종료됨...");

	}

}
