package com.kh.example.chap02_tryCatch.Controller;

import java.io.IOException;

public class TryCatchController {
	public void method1() {
		System.out.println("method1() 호출됨...");
		try {
			method2();
//		} catch (Exception e) { // 위에 있으면 안되는 이유 : IOException보다 Exception이 범위가 더 넓어서 try catch에서 Exception을 위에다 쓰면 오류가 생김
//			System.out.println("Exception으로 잡음");
		} catch (IOException e) { // IOException e = new IOException();
//			e.printStackTrace();
			System.out.println(e.getMessage());
		} finally {
			System.out.println("method2() 호출됨...");
		}
		System.out.println("예외 발생 여부와 상관 없이 무조건 실행");
	}
	
	public void method2() throws IOException {
		System.out.println("method2() 호출됨...");
		throw new IOException("강제 예외 발생");
//		System.out.println("method2() 종료됨...");
	}

}
