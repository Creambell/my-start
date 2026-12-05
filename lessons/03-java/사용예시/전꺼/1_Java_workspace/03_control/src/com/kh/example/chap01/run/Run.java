package com.kh.example.chap01.run;

import com.kh.example.chap01.condition.A_If;
import com.kh.example.chap01.condition.B_Switch;

public class Run {
	public static void main(String [] args) {
	A_If ai = new A_If(); // A_If 는 클래스(참조자료형) 변수명(ai) 둘다 stack 이라는 공간에 생김. 
						  // ai 안에 new(연산자) ...을 대입하는거다 . 연산자 (heap 메모리 영역에 새롭게 공간을 만들어 준다)
						  // new 연산자는 heap 메모리 영역에 공간을 새롭게 생성함과 동시에 주소값 까지 생성을 한다.
						  // 주소값은 16진수로 되어있다. new A_If();은 주소값을 뱉게 된다.
						  // JAVA가 주소값을 숨겨놨기 때문에 주소값을 알아낼 순 없다.
						  // 주소값이 =(대입연산자)의 의해서 ai에 담기게 된다. 
						  // 참조자료형은 주소값을 가지고 있다. (실제 데이터는 heap메모리 안에 있다) 변수에는 ai 메모리에 있는 주소값만 가지고 있다.
						  // 
//	System.out.println(new A_If());
//	System.out.println(new A_If());
		
		
//		A_If ai = new A_If();
//		A_If ai2 = ai;
//		System.out.println(ai == ai2); // 는 주소값이 같다 (얕은 복사라 얘기 함)
//		
//		A_If ai3 = new A_If();
//		System.out.println(ai == ai3);  // 는 주소값이 다르다 (new 아에 새로운 것을 만든 것 이기 때문)
		
		
		
		
//	ai.method1();
//	ai.method2();
//	ai.method3();
//	ai.method4();
//	ai.method5();
	
	B_Switch bs = new B_Switch();
//	bs.method1();
//	bs.method2();
//	bs.method3();
//	bs.method4();
	}
}