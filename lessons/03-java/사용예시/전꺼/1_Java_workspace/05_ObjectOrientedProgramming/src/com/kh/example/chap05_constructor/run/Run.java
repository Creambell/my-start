package com.kh.example.chap05_constructor.run;

import com.kh.example.chap05_constructor.model.vo.User;

public class Run {
	public static void main(String[] args) {
		User u1 = new User();
		u1.inform(); // null, null, 0, 0.000000
					 // user01, 최민준, 20, 1234.50000000
		
		User u2 = new User("user02", "최민준", 25, 123.4);
		u2.inform(); // user01, 최민준, 20, 1234.50000000
		
		User u3 = new User("user03", "아이고");
		u3.inform();
	}
}
