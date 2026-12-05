package com.kh.example.practice1.run;

import com.kh.example.practice1.model.vo.Member.Member;

public class Run {
	public static void main(String[] args) {
		Member m = new Member();
		m.changeName("홍길동");
		m.printName();
	}
}
