package com.kh.example.chap01_throws.run;

import com.kh.example.chap01_throws.controller.ThrowsController;

public class Run {
//	public static void main(String[] args) throws Exception {
	public static void main(String[] args) {
		ThrowsController tc = new ThrowsController();

		try {
			tc.method1(); // 한번 더 던지면 Console 화면에서 에러표시(비정상 종료)
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace(); // 어디에 문제가 났는지 알려주는 코드(콘솔에서 빨간줄은 무엇을 잡았는지 알려주는 거임)발생했다는 말이 없이 그냥 보고서임. print만 해준 것
								 // 예외를 강제 발생 시킬때 throw(인자)안에 메세지(String)를 써주면 같이 뜸
			//			System.out.println("예외를 잡았습니다"); // 빨간줄처럼 나오는게 싫으면 이렇게 쓰삼
		} 
		
		System.out.println("정상적으로 종료됨...");
	}
}
