package com.kh.example.chap02_class.run;

import com.kh.example.chap02_class.controller.DefaultClass;
import com.kh.example.chap02_class.controller.publicClass;

public class Run {
	public static void main(String[] args) {
		publicClass pc = new publicClass();
		pc.test();
		DefaultClass dc = new DefaultClass();
		// 같은 패키지에서만 접근이 가능한 default 접근제한자를 사용한 클래스이기 때문에
		// 외부 패키지에서 접근 불가능 
		
	}

}
