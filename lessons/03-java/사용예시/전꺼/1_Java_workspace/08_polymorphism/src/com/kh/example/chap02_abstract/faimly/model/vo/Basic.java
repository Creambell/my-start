package com.kh.example.chap02_abstract.faimly.model.vo;

import java.io.Serializable;

public interface Basic extends Cloneable, Serializable{ // 인터페이스는 다중상속이 가능함
	//							Marker Interface(클래스의 특성을 알려주는거지 기능을 알려주는것이 아님)
	
	// private int a;
	// Illegal modifier for the interface field Basic.a; only public, static & final are permitted

	/*public static final*/ double PI = 3.14;

	public abstract void eat();
	void sleep();
}
