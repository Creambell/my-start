package com.kh.test.model.vo;

public class Student {
	private String name;
	private int score;

	public Student() {}
	public Student(String name, int score) { 
		// 매개변수있는 생성자를 만들어줌(add에서 매개변수 있는 생성자를 호출하고 있는데 없어서 추가)
		this.name = name;
		this.score = score;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return name + " 학생의 점수 : " + score + "점";
// 결과값 출력을 위해 형식을 맞춰줌
	}
} // Object class를 toString은 주소값을 대푯값으로 반환하는 메소드 // toString은 문자열 형태로 반환하는 것이다

//return name + " 학생의 점수 : " + score + "점";







