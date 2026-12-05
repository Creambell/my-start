package com.kh.example.practice1.model.vo;

public class Member {
	private String memberld;
	private String memberPwd;
	private String memberName;
	private int age;
	private char gender;
	private String phone;
	private String email;
	
	public void changeName(String name) { // 외부로 부터 이름을 받아 와야 하니까 매개변수(String name)를 씀
//		System.out.println(memberame); 값이 비워지면 안되므로 String의 기본값인 null값으로 출력된다
		memberName = name; // memberName 에 name매개변수에 이름을 입력		
	}
	public void printName() {
		System.out.println(memberName);
	}

}
