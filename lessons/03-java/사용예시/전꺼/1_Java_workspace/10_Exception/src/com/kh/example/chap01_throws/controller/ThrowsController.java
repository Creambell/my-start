package com.kh.example.chap01_throws.controller;

public class ThrowsController {
	public void method1() throws Exception {
		System.out.println("method1() 호출됨...");
		method2(); // 한번더 위임하면 메인메소드로 넘어감
		System.out.println("method1() 종료됨...");
	}

	public void method2() throws Exception {
		System.out.println("method2() 호출됨...");
		method3(); // 나를 호출한 메소드에게 위임되기 때문에 또 빨간줄 뜸 / 던지거나 /catch로 감싸거나 2가지 생김
		System.out.println("method2() 종료됨..."); // 그러나 catch로 감싸면 불을 지르자 마자 끈거나 마찬가지라 의미 없음(무언가 에러를 강제 발생시킨 이유가 사라짐)
	}

	public void method3() throws Exception { // method2에게 던지기
		System.out.println("method3() 호출됨...");
		throw new Exception("throws연습을 위한 예외 강제 발생"); // 밑에 아무리 중요한코드가 있더라도 실행 안됨(해결방안이 remove(삭제) 밖에 없음
//		System.out.println("method3() 종료됨...");
	}
}
