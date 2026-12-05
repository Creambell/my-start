package com.kh.example.chap02_abstract.faimly.controller;

import com.kh.example.chap02_abstract.faimly.model.vo.Baby;
import com.kh.example.chap02_abstract.faimly.model.vo.Basic;
import com.kh.example.chap02_abstract.faimly.model.vo.Family;
import com.kh.example.chap02_abstract.faimly.model.vo.Mother;

public class FamilyController {
	public void method() {
//		Family f = new Family();
//		Basic  b = new Basic();
		
		Mother m1 = new Mother();
		Baby b1 = new Baby();
		
		Family f = new Mother();
		Basic b = new Baby();
	}
}
