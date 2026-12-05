package com.kh.example.chap02_abstract.family.controller;

import com.kh.example.chap02_abstract.family.model.vo.Baby;
import com.kh.example.chap02_abstract.family.model.vo.Basic;
import com.kh.example.chap02_abstract.family.model.vo.Family;
import com.kh.example.chap02_abstract.family.model.vo.Mother;

public class FamilyController {
	public void method() {
		// Family : 추상 클래스
		// Basic : 인터페이스
		// ==> 객체 생성 불가능, 레퍼런스 타입 가능 
//		Family f = new Family();
//		Basic b = new Basic();
			
			
		Mother m1 = new Mother();
		Baby b1 = new Baby();
			
		Family f = new Mother();
		Basic b = new Baby();
	}
}

