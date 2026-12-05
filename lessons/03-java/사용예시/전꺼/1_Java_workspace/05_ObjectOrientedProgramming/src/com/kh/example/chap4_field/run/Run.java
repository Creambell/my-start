package com.kh.example.chap4_field.run;

import com.kh.example.chap4_field.controller.KindsOfVariable2;

public class Run {
	public static void main(String[] args) {
		KindsOfVariable2 kov = new KindsOfVariable2();
//		System.out.println(kov.staticNum);
		System.out.println(KindsOfVariable2.staticNum);
		
		kov.test();
		// testNum : 11
		// staticTestNum : 11
		kov.test();
		// testNum : 12
		// staticTestNum : 12
		kov.test();
		// testNum : 13
		// staticTestNum : 13
		
		KindsOfVariable2 kov2 = new KindsOfVariable2();
		kov2.test();
	}
}
