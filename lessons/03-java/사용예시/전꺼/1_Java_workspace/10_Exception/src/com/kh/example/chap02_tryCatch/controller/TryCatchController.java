package com.kh.example.chap02_tryCatch.controller;

import java.io.IOException;

public class TryCatchController {
	public void method1() {
		System.out.println("method1() 호출됨...");
		try {
			method2();
			
		} /*catch(Exception e) { // 위에 있으면 안되는 이유:  Exception이 더 상위 클래스니까 아래있는 IOException을 처리할수 없는거임.
			System.out.println("Exception으로 잡음");
		}*/ catch (IOException e) { // IOException e = new IOException();
			// TODO Auto-generated catch block
//			e.printStackTrace();
			System.out.println(e.getMessage());
		}catch(Exception e) {
			System.out.println("Exception으로 잡음");
		}  finally {
			System.out.println("예외 발생 여부와 상관 없이 무조건 수행");
		}
		System.out.println("method1() 종료됨...");
	}
	
	public void method2() throws IOException {
		System.out.println("method1() 호출됨...");
		throw new IOException("강제 예외 발생");
//		System.out.println("method1() 종료됨...");
	}
}
