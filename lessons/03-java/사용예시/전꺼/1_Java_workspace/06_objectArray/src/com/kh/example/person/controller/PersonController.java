package com.kh.example.person.controller;

import com.kh.example.person.model.vo.Person;

public class PersonController {
	public void method() {
		// Person 객체가 들어갈 수 있는 5개의 공간 pArr 생성
		Person[] pArr= new Person[5];
		System.out.println("pArr : " + pArr);
		for(int i = 0; i < pArr.length; i++) {
			System.out.println("pArr[" + i + "] : " + pArr[i]);
		}
		
		// 현재 각 index에는 참조 자료형의 기본값 null이 들어가있어 아래 코드는 NullPointerException발생
		
		pArr[0] = new Person();
		pArr[1] = new Person("홍길동", 10);
		pArr[2] = new Person("김길동", 30, '남', 184.5, 68.3);
		pArr[3] = new Person("이길동", 20, '남', 180.1, 67.8);
		pArr[4] = new Person("정길동", 25, '여', 170.2, 55.3);
		
		for(int i = 0; i < pArr.length; i++) {
			System.out.println("pArr[" + i + "] : " + pArr[i]);
		}
		
		for(int i = 0; i < pArr.length; i++) {
			System.out.println(pArr[i].personInfo());
		}
		
		Person[] pArr2= {new Person(),
						 new Person("홍길동", 40, '남', 174.5, 75.6),
						 new Person("장아찌", 31)};
		
		for(int i = 0; i < pArr2.length; i++) {
			System.out.println("pArr2[" + i + "] : " + pArr2[i]);
			System.out.println(pArr2[i].personInfo());
		}
	}
}
