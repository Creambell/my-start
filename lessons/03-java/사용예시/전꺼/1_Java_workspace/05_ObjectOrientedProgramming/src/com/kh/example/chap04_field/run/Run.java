package com.kh.example.chap04_field.run;

import java.util.Arrays;

import com.kh.example.chap04_field.controller.KindsOfVariable2;

public class Run {
	public static void main(String[] args) {
		KindsOfVariable2 kov = new KindsOfVariable2();
		
//		System.out.println(kov.staticNum); // 신호등 건널 때 뒤로 걷는거
		System.out.println(KindsOfVariable2.staticNum); // static필드는 웬만하면 static방법으로 불러옴
		
		kov.test();
		// testNum : 11
		// staticTestNum : 11
		kov.test();
		// testNum : 12
		// staticTestNum : 12
		kov.test();
		// testNum : 13
		// staticTestNum : 13
		
		KindsOfVariable2 kov2 = new KindsOfVariable2(); // stack과 heap만 새로 만들어짐.
//		인스턴스 변수와 인스턴스 메소드는 객체가 만들어 질 때 시작한다. 그리고 객체가 끝나면 사라진다.
//		스태틱은 프로그램 시작하면서 생기면서 프로그램이 끝날때 사라져서 아무리 많은 객체를 만들어도
//		살아있기 때문에 여려 객체에서 공유하면서 할 수 있다.
//		진짜 공유해야 되는 거, 다른곳에서도 쓸 것만 static을 붙여야함
//		안그러면 메모리가 넘쳐서 오류남. 
		kov2.test();
		// testNum : 11
		// staticTestNum : 14
		
		
		// static명.staticNum으로 불러오는게 방법
//		Math.random();
//		Integer.parseInt("");
//		Arrays.toString(null);			등이 다 static 변수 (ctrl클릭하면 나옴)
//		System.arraycopy(null, 0, kov, 0, 0);
//		Arrays.copyOf(null, 0);
		
	}

}
