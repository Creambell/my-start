package com.kh.example.chap05_constructor.model.vo;

public class User {
	private String userId;
	private String userName;
	private int age;
	private double point;
	
	// 기본 생성자
	public User() {
		//System.out.println("기본생성자 User()");
		userId = "user01";
		userName = "최민준";
		age = 20;
		point = 1234.5;
	}
	
	// 매개변수 있는 생성자
	public User(String userId, String userName, int age, double point) {
		// 지역변수와 필드의 이름이 같으면 메소드에서 지역변수가 우선권을 갖기 때문에 this 추가
		this(userId, userName);
		// this.userId = userId;
		// this.userName = userName;
		this.age = age;
		this.point = point;
	}
	
	public User(String userId, String userName) {
		this.userId = userId;
		this.userName = userName;
	}
	
	public void inform() {
		System.out.printf("%s, %s, %d, %f\n", userId, userName, age, point);
	}
}
