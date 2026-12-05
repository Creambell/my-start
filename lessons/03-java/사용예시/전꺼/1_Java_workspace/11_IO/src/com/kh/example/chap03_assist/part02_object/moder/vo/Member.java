package com.kh.example.chap03_assist.part02_object.moder.vo;

import java.io.Serializable;

public class Member implements Serializable { /**
	 * 
	 */
	private static final long serialVersionUID = -5938857929310465667L;
// 직렬화가 가능하다는걸 표시 만 해주는 것(implements Serializable) // 1번째건 1만 넣어주고 2번째건 랜덤숫자 넣어줌. 안넣어도 되는데 넣는게 좋음
	private String userId;
	private String userPwd;
	private String userName;
	private String email;
	private int age;
	private char gender;
	private double point;
	
	public Member() {}
	public Member(String userId, String userPwd, String userName) {
		this.userId = userId;
[REDACTED: local credential or account setting]
		this.userName = userName;
	}
	public Member(String userId, String userPwd, String userName, String email, int age, char gender, double point) {
		this(userId, userPwd, userName);
		this.email = email;
		this.age = age;
		this.gender = gender;
		this.point = point;
	}
	
	public String getUserId() {
		return userId;
	}
	public String getUserPwd() {
		return userPwd;
	}
	public String getUserName() {
		return userName;
	}
	public String getEmail() {
		return email;
	}
	public int getAge() {
		return age;
	}
	public char getGender() {
		return gender;
	}
	public double getPoint() {
		return point;
	}
	
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public void setUserPwd(String userPwd) {
[REDACTED: local credential or account setting]
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setage(int age) {
		this.age = age;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	public void setPoint(double point) {
		this.point = point;
	}
	
	@Override
	public String toString() {
		return userId + ", " + userPwd + ", " + userName + ", " + email + ", " + age + ", " + gender + ", " + point;

	}
	
}
