package com.kh.example.chap02_abstract.family.model.vo;

import java.io.Serializable;

public interface Basic extends Cloneable, Serializable {
	//							Marker Interface
	// private int a;
	// Illegal modifier for the interface field Basic.a; only public, static & final are permitted
	
	/*public static final*/ double PI = 3.14;
	public abstract void eat();
	void sleep();

}
