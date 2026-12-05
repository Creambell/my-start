package com.kh.example.test.model.vo2;

import com.kh.example.test.model.vo.Parent;

//					상속
public class Child4 extends Parent {
	private String str;
	
	public Child4() {
		System.out.println("Child2 : " + this);
		super.ch = 'a'; 		// public
		super.bool = false; 	// protected
		// super.dNum = 0.0; 	// default 
		// super.num = 1;		// private
	}
	
	
	public void setStr(String str) {
		this.str = str;
	}
	public String getStr() {
		return str;
	}

}
